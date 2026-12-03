package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class k07 extends MediaRouter.Callback {
    public final pk8 a;

    public k07(pk8 pk8Var) {
        this.a = pk8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        pk8 pk8Var = this.a;
        if (pk8Var.n(routeInfo)) {
            pk8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        pk8 pk8Var = this.a;
        pk8Var.getClass();
        if (pk8.s(routeInfo) == null && (o = pk8Var.o(routeInfo)) >= 0) {
            nk8 nk8Var = (nk8) pk8Var.H.get(o);
            String str2 = nk8Var.b;
            CharSequence name = nk8Var.a.getName(pk8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            zy6 zy6Var = new zy6(str2, str);
            pk8Var.u(nk8Var, zy6Var);
            nk8Var.c = zy6Var.b();
            pk8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        pk8 pk8Var = this.a;
        int o = pk8Var.o(routeInfo);
        if (o >= 0) {
            nk8 nk8Var = (nk8) pk8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != nk8Var.c.a.getInt("presentationDisplayId", -1)) {
                az6 az6Var = nk8Var.c;
                if (az6Var != null) {
                    Bundle bundle = new Bundle(az6Var.a);
                    ArrayList c = az6Var.c();
                    ArrayList b = az6Var.b();
                    HashSet a = az6Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    nk8Var.c = new az6(bundle);
                    pk8Var.y();
                    return;
                }
                nf6.i("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        pk8 pk8Var = this.a;
        pk8Var.getClass();
        if (pk8.s(routeInfo) == null && (o = pk8Var.o(routeInfo)) >= 0) {
            pk8Var.H.remove(o);
            pk8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        f07 a;
        pk8 pk8Var = this.a;
        if (routeInfo == pk8Var.s.getSelectedRoute(8388611)) {
            ok8 s = pk8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = pk8Var.o(routeInfo);
            if (o >= 0) {
                j35 j35Var = pk8Var.r;
                String str = ((nk8) pk8Var.H.get(o)).b;
                j35Var.a.removeMessages(262);
                e07 d = j35Var.d(j35Var.s);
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
        pk8 pk8Var = this.a;
        pk8Var.getClass();
        if (pk8.s(routeInfo) == null && (o = pk8Var.o(routeInfo)) >= 0) {
            nk8 nk8Var = (nk8) pk8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != nk8Var.c.a.getInt("volume")) {
                az6 az6Var = nk8Var.c;
                if (az6Var != null) {
                    Bundle bundle = new Bundle(az6Var.a);
                    ArrayList c = az6Var.c();
                    ArrayList b = az6Var.b();
                    HashSet a = az6Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    nk8Var.c = new az6(bundle);
                    pk8Var.y();
                    return;
                }
                nf6.i("descriptor must not be null");
            }
        }
    }
}
