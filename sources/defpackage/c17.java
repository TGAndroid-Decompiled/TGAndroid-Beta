package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class c17 extends MediaRouter.Callback {
    public final em8 a;

    public c17(em8 em8Var) {
        this.a = em8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        em8 em8Var = this.a;
        if (em8Var.n(routeInfo)) {
            em8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        em8 em8Var = this.a;
        em8Var.getClass();
        if (em8.s(routeInfo) == null && (o = em8Var.o(routeInfo)) >= 0) {
            cm8 cm8Var = (cm8) em8Var.H.get(o);
            String str2 = cm8Var.b;
            CharSequence name = cm8Var.a.getName(em8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            rz6 rz6Var = new rz6(str2, str);
            em8Var.u(cm8Var, rz6Var);
            cm8Var.c = rz6Var.b();
            em8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        em8 em8Var = this.a;
        int o = em8Var.o(routeInfo);
        if (o >= 0) {
            cm8 cm8Var = (cm8) em8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != cm8Var.c.a.getInt("presentationDisplayId", -1)) {
                sz6 sz6Var = cm8Var.c;
                if (sz6Var != null) {
                    Bundle bundle = new Bundle(sz6Var.a);
                    ArrayList c = sz6Var.c();
                    ArrayList b = sz6Var.b();
                    HashSet a = sz6Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    cm8Var.c = new sz6(bundle);
                    em8Var.y();
                    return;
                }
                eg6.i("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        em8 em8Var = this.a;
        em8Var.getClass();
        if (em8.s(routeInfo) == null && (o = em8Var.o(routeInfo)) >= 0) {
            em8Var.H.remove(o);
            em8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        x07 a;
        em8 em8Var = this.a;
        if (routeInfo == em8Var.s.getSelectedRoute(8388611)) {
            dm8 s = em8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = em8Var.o(routeInfo);
            if (o >= 0) {
                z35 z35Var = em8Var.r;
                String str = ((cm8) em8Var.H.get(o)).b;
                z35Var.a.removeMessages(262);
                w07 d = z35Var.d(z35Var.s);
                if (d != null && (a = d.a(str)) != null) {
                    a.l();
                }
            }
        }
    }

    @Override
    public final void onRouteUngrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup) {
        this.a.getClass();
    }

    @Override
    public final void onRouteUnselected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        this.a.getClass();
    }

    @Override
    public final void onRouteVolumeChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        em8 em8Var = this.a;
        em8Var.getClass();
        if (em8.s(routeInfo) == null && (o = em8Var.o(routeInfo)) >= 0) {
            cm8 cm8Var = (cm8) em8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != cm8Var.c.a.getInt("volume")) {
                sz6 sz6Var = cm8Var.c;
                if (sz6Var != null) {
                    Bundle bundle = new Bundle(sz6Var.a);
                    ArrayList c = sz6Var.c();
                    ArrayList b = sz6Var.b();
                    HashSet a = sz6Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    cm8Var.c = new sz6(bundle);
                    em8Var.y();
                    return;
                }
                eg6.i("descriptor must not be null");
            }
        }
    }
}
