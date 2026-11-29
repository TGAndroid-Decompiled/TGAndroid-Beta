package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class ly6 extends MediaRouter.Callback {
    public final vh8 a;

    public ly6(vh8 vh8Var) {
        this.a = vh8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        vh8 vh8Var = this.a;
        if (vh8Var.n(routeInfo)) {
            vh8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        vh8 vh8Var = this.a;
        vh8Var.getClass();
        if (vh8.s(routeInfo) == null && (o = vh8Var.o(routeInfo)) >= 0) {
            th8 th8Var = (th8) vh8Var.H.get(o);
            String str2 = th8Var.b;
            CharSequence name = th8Var.a.getName(vh8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            bx6 bx6Var = new bx6(str2, str);
            vh8Var.u(th8Var, bx6Var);
            th8Var.c = bx6Var.b();
            vh8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        vh8 vh8Var = this.a;
        int o = vh8Var.o(routeInfo);
        if (o >= 0) {
            th8 th8Var = (th8) vh8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != th8Var.c.a.getInt("presentationDisplayId", -1)) {
                cx6 cx6Var = th8Var.c;
                if (cx6Var != null) {
                    Bundle bundle = new Bundle(cx6Var.a);
                    ArrayList c = cx6Var.c();
                    ArrayList b = cx6Var.b();
                    HashSet a = cx6Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    th8Var.c = new cx6(bundle);
                    vh8Var.y();
                    return;
                }
                no5.i("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        vh8 vh8Var = this.a;
        vh8Var.getClass();
        if (vh8.s(routeInfo) == null && (o = vh8Var.o(routeInfo)) >= 0) {
            vh8Var.H.remove(o);
            vh8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        gy6 a;
        vh8 vh8Var = this.a;
        if (routeInfo == vh8Var.s.getSelectedRoute(8388611)) {
            uh8 s = vh8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = vh8Var.o(routeInfo);
            if (o >= 0) {
                t15 t15Var = vh8Var.r;
                String str = ((th8) vh8Var.H.get(o)).b;
                t15Var.a.removeMessages(262);
                fy6 d = t15Var.d(t15Var.s);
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
        vh8 vh8Var = this.a;
        vh8Var.getClass();
        if (vh8.s(routeInfo) == null && (o = vh8Var.o(routeInfo)) >= 0) {
            th8 th8Var = (th8) vh8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != th8Var.c.a.getInt("volume")) {
                cx6 cx6Var = th8Var.c;
                if (cx6Var != null) {
                    Bundle bundle = new Bundle(cx6Var.a);
                    ArrayList c = cx6Var.c();
                    ArrayList b = cx6Var.b();
                    HashSet a = cx6Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    th8Var.c = new cx6(bundle);
                    vh8Var.y();
                    return;
                }
                no5.i("descriptor must not be null");
            }
        }
    }
}
