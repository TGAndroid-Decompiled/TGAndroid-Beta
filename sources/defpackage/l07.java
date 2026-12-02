package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class l07 extends MediaRouter.Callback {
    public final qk8 a;

    public l07(qk8 qk8Var) {
        this.a = qk8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        qk8 qk8Var = this.a;
        if (qk8Var.n(routeInfo)) {
            qk8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        qk8 qk8Var = this.a;
        qk8Var.getClass();
        if (qk8.s(routeInfo) == null && (o = qk8Var.o(routeInfo)) >= 0) {
            ok8 ok8Var = (ok8) qk8Var.H.get(o);
            String str2 = ok8Var.b;
            CharSequence name = ok8Var.a.getName(qk8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            az6 az6Var = new az6(str2, str);
            qk8Var.u(ok8Var, az6Var);
            ok8Var.c = az6Var.b();
            qk8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        qk8 qk8Var = this.a;
        int o = qk8Var.o(routeInfo);
        if (o >= 0) {
            ok8 ok8Var = (ok8) qk8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != ok8Var.c.a.getInt("presentationDisplayId", -1)) {
                bz6 bz6Var = ok8Var.c;
                if (bz6Var != null) {
                    Bundle bundle = new Bundle(bz6Var.a);
                    ArrayList c = bz6Var.c();
                    ArrayList b = bz6Var.b();
                    HashSet a = bz6Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    ok8Var.c = new bz6(bundle);
                    qk8Var.y();
                    return;
                }
                of6.i("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        qk8 qk8Var = this.a;
        qk8Var.getClass();
        if (qk8.s(routeInfo) == null && (o = qk8Var.o(routeInfo)) >= 0) {
            qk8Var.H.remove(o);
            qk8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        g07 a;
        qk8 qk8Var = this.a;
        if (routeInfo == qk8Var.s.getSelectedRoute(8388611)) {
            pk8 s = qk8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = qk8Var.o(routeInfo);
            if (o >= 0) {
                k35 k35Var = qk8Var.r;
                String str = ((ok8) qk8Var.H.get(o)).b;
                k35Var.a.removeMessages(262);
                f07 d = k35Var.d(k35Var.s);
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
        qk8 qk8Var = this.a;
        qk8Var.getClass();
        if (qk8.s(routeInfo) == null && (o = qk8Var.o(routeInfo)) >= 0) {
            ok8 ok8Var = (ok8) qk8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != ok8Var.c.a.getInt("volume")) {
                bz6 bz6Var = ok8Var.c;
                if (bz6Var != null) {
                    Bundle bundle = new Bundle(bz6Var.a);
                    ArrayList c = bz6Var.c();
                    ArrayList b = bz6Var.b();
                    HashSet a = bz6Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    ok8Var.c = new bz6(bundle);
                    qk8Var.y();
                    return;
                }
                of6.i("descriptor must not be null");
            }
        }
    }
}
