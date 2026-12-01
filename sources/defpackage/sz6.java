package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class sz6 extends MediaRouter.Callback {
    public final yj8 a;

    public sz6(yj8 yj8Var) {
        this.a = yj8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        yj8 yj8Var = this.a;
        if (yj8Var.n(routeInfo)) {
            yj8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        yj8 yj8Var = this.a;
        yj8Var.getClass();
        if (yj8.s(routeInfo) == null && (o = yj8Var.o(routeInfo)) >= 0) {
            wj8 wj8Var = (wj8) yj8Var.H.get(o);
            String str2 = wj8Var.b;
            CharSequence name = wj8Var.a.getName(yj8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            hy6 hy6Var = new hy6(str2, str);
            yj8Var.u(wj8Var, hy6Var);
            wj8Var.c = hy6Var.b();
            yj8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        yj8 yj8Var = this.a;
        int o = yj8Var.o(routeInfo);
        if (o >= 0) {
            wj8 wj8Var = (wj8) yj8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != wj8Var.c.a.getInt("presentationDisplayId", -1)) {
                iy6 iy6Var = wj8Var.c;
                if (iy6Var != null) {
                    Bundle bundle = new Bundle(iy6Var.a);
                    ArrayList c = iy6Var.c();
                    ArrayList b = iy6Var.b();
                    HashSet a = iy6Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    wj8Var.c = new iy6(bundle);
                    yj8Var.y();
                    return;
                }
                ue6.j("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        yj8 yj8Var = this.a;
        yj8Var.getClass();
        if (yj8.s(routeInfo) == null && (o = yj8Var.o(routeInfo)) >= 0) {
            yj8Var.H.remove(o);
            yj8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        nz6 a;
        yj8 yj8Var = this.a;
        if (routeInfo == yj8Var.s.getSelectedRoute(8388611)) {
            xj8 s = yj8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = yj8Var.o(routeInfo);
            if (o >= 0) {
                q25 q25Var = yj8Var.r;
                String str = ((wj8) yj8Var.H.get(o)).b;
                q25Var.a.removeMessages(262);
                mz6 d = q25Var.d(q25Var.s);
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
        yj8 yj8Var = this.a;
        yj8Var.getClass();
        if (yj8.s(routeInfo) == null && (o = yj8Var.o(routeInfo)) >= 0) {
            wj8 wj8Var = (wj8) yj8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != wj8Var.c.a.getInt("volume")) {
                iy6 iy6Var = wj8Var.c;
                if (iy6Var != null) {
                    Bundle bundle = new Bundle(iy6Var.a);
                    ArrayList c = iy6Var.c();
                    ArrayList b = iy6Var.b();
                    HashSet a = iy6Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    wj8Var.c = new iy6(bundle);
                    yj8Var.y();
                    return;
                }
                ue6.j("descriptor must not be null");
            }
        }
    }
}
