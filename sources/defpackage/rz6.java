package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class rz6 extends MediaRouter.Callback {
    public final ak8 a;

    public rz6(ak8 ak8Var) {
        this.a = ak8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        ak8 ak8Var = this.a;
        if (ak8Var.n(routeInfo)) {
            ak8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        ak8 ak8Var = this.a;
        ak8Var.getClass();
        if (ak8.s(routeInfo) == null && (o = ak8Var.o(routeInfo)) >= 0) {
            yj8 yj8Var = (yj8) ak8Var.H.get(o);
            String str2 = yj8Var.b;
            CharSequence name = yj8Var.a.getName(ak8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            gy6 gy6Var = new gy6(str2, str);
            ak8Var.u(yj8Var, gy6Var);
            yj8Var.c = gy6Var.b();
            ak8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        ak8 ak8Var = this.a;
        int o = ak8Var.o(routeInfo);
        if (o >= 0) {
            yj8 yj8Var = (yj8) ak8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != yj8Var.c.a.getInt("presentationDisplayId", -1)) {
                hy6 hy6Var = yj8Var.c;
                if (hy6Var != null) {
                    Bundle bundle = new Bundle(hy6Var.a);
                    ArrayList c = hy6Var.c();
                    ArrayList b = hy6Var.b();
                    HashSet a = hy6Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    yj8Var.c = new hy6(bundle);
                    ak8Var.y();
                    return;
                }
                te6.i("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        ak8 ak8Var = this.a;
        ak8Var.getClass();
        if (ak8.s(routeInfo) == null && (o = ak8Var.o(routeInfo)) >= 0) {
            ak8Var.H.remove(o);
            ak8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        mz6 a;
        ak8 ak8Var = this.a;
        if (routeInfo == ak8Var.s.getSelectedRoute(8388611)) {
            zj8 s = ak8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = ak8Var.o(routeInfo);
            if (o >= 0) {
                p25 p25Var = ak8Var.r;
                String str = ((yj8) ak8Var.H.get(o)).b;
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
        ak8 ak8Var = this.a;
        ak8Var.getClass();
        if (ak8.s(routeInfo) == null && (o = ak8Var.o(routeInfo)) >= 0) {
            yj8 yj8Var = (yj8) ak8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != yj8Var.c.a.getInt("volume")) {
                hy6 hy6Var = yj8Var.c;
                if (hy6Var != null) {
                    Bundle bundle = new Bundle(hy6Var.a);
                    ArrayList c = hy6Var.c();
                    ArrayList b = hy6Var.b();
                    HashSet a = hy6Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    yj8Var.c = new hy6(bundle);
                    ak8Var.y();
                    return;
                }
                te6.i("descriptor must not be null");
            }
        }
    }
}
