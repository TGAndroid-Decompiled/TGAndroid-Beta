package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class m87 extends MediaRouter.Callback {
    public final xu8 a;

    public m87(xu8 xu8Var) {
        this.a = xu8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        xu8 xu8Var = this.a;
        if (xu8Var.n(routeInfo)) {
            xu8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        xu8 xu8Var = this.a;
        xu8Var.getClass();
        if (xu8.s(routeInfo) == null && (o = xu8Var.o(routeInfo)) >= 0) {
            vu8 vu8Var = (vu8) xu8Var.K.get(o);
            String str2 = vu8Var.b;
            CharSequence name = vu8Var.a.getName(xu8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            c77 c77Var = new c77(str2, str);
            xu8Var.u(vu8Var, c77Var);
            vu8Var.c = c77Var.b();
            xu8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        xu8 xu8Var = this.a;
        int o = xu8Var.o(routeInfo);
        if (o >= 0) {
            vu8 vu8Var = (vu8) xu8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != vu8Var.c.a.getInt("presentationDisplayId", -1)) {
                d77 d77Var = vu8Var.c;
                if (d77Var != null) {
                    Bundle bundle = new Bundle(d77Var.a);
                    ArrayList c = d77Var.c();
                    ArrayList b = d77Var.b();
                    HashSet a = d77Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    vu8Var.c = new d77(bundle);
                    xu8Var.y();
                    return;
                }
                nn6.k("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        xu8 xu8Var = this.a;
        xu8Var.getClass();
        if (xu8.s(routeInfo) == null && (o = xu8Var.o(routeInfo)) >= 0) {
            xu8Var.K.remove(o);
            xu8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        h87 a;
        xu8 xu8Var = this.a;
        if (routeInfo == xu8Var.s.getSelectedRoute(8388611)) {
            wu8 s = xu8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = xu8Var.o(routeInfo);
            if (o >= 0) {
                la5 la5Var = xu8Var.r;
                String str = ((vu8) xu8Var.K.get(o)).b;
                la5Var.a.removeMessages(262);
                g87 d = la5Var.d(la5Var.s);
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
        xu8 xu8Var = this.a;
        xu8Var.getClass();
        if (xu8.s(routeInfo) == null && (o = xu8Var.o(routeInfo)) >= 0) {
            vu8 vu8Var = (vu8) xu8Var.K.get(o);
            int volume = routeInfo.getVolume();
            if (volume != vu8Var.c.a.getInt("volume")) {
                d77 d77Var = vu8Var.c;
                if (d77Var != null) {
                    Bundle bundle = new Bundle(d77Var.a);
                    ArrayList c = d77Var.c();
                    ArrayList b = d77Var.b();
                    HashSet a = d77Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    vu8Var.c = new d77(bundle);
                    xu8Var.y();
                    return;
                }
                nn6.k("descriptor must not be null");
            }
        }
    }
}
