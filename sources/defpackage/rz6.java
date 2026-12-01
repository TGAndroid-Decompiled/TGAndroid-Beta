package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class rz6 extends MediaRouter.Callback {
    public final wj8 a;

    public rz6(wj8 wj8Var) {
        this.a = wj8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        wj8 wj8Var = this.a;
        if (wj8Var.n(routeInfo)) {
            wj8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        wj8 wj8Var = this.a;
        wj8Var.getClass();
        if (wj8.s(routeInfo) == null && (o = wj8Var.o(routeInfo)) >= 0) {
            uj8 uj8Var = (uj8) wj8Var.H.get(o);
            String str2 = uj8Var.b;
            CharSequence name = uj8Var.a.getName(wj8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            gy6 gy6Var = new gy6(str2, str);
            wj8Var.u(uj8Var, gy6Var);
            uj8Var.c = gy6Var.b();
            wj8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        wj8 wj8Var = this.a;
        int o = wj8Var.o(routeInfo);
        if (o >= 0) {
            uj8 uj8Var = (uj8) wj8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != uj8Var.c.a.getInt("presentationDisplayId", -1)) {
                hy6 hy6Var = uj8Var.c;
                if (hy6Var != null) {
                    Bundle bundle = new Bundle(hy6Var.a);
                    ArrayList c = hy6Var.c();
                    ArrayList b = hy6Var.b();
                    HashSet a = hy6Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    uj8Var.c = new hy6(bundle);
                    wj8Var.y();
                    return;
                }
                te6.j("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        wj8 wj8Var = this.a;
        wj8Var.getClass();
        if (wj8.s(routeInfo) == null && (o = wj8Var.o(routeInfo)) >= 0) {
            wj8Var.H.remove(o);
            wj8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        mz6 a;
        wj8 wj8Var = this.a;
        if (routeInfo == wj8Var.s.getSelectedRoute(8388611)) {
            vj8 s = wj8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = wj8Var.o(routeInfo);
            if (o >= 0) {
                p25 p25Var = wj8Var.r;
                String str = ((uj8) wj8Var.H.get(o)).b;
                p25Var.a.removeMessages(262);
                lz6 d = p25Var.d(p25Var.s);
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
        wj8 wj8Var = this.a;
        wj8Var.getClass();
        if (wj8.s(routeInfo) == null && (o = wj8Var.o(routeInfo)) >= 0) {
            uj8 uj8Var = (uj8) wj8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != uj8Var.c.a.getInt("volume")) {
                hy6 hy6Var = uj8Var.c;
                if (hy6Var != null) {
                    Bundle bundle = new Bundle(hy6Var.a);
                    ArrayList c = hy6Var.c();
                    ArrayList b = hy6Var.b();
                    HashSet a = hy6Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    uj8Var.c = new hy6(bundle);
                    wj8Var.y();
                    return;
                }
                te6.j("descriptor must not be null");
            }
        }
    }
}
