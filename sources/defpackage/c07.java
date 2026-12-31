package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class c07 extends MediaRouter.Callback {
    public final tk8 a;

    public c07(tk8 tk8Var) {
        this.a = tk8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        tk8 tk8Var = this.a;
        if (tk8Var.n(routeInfo)) {
            tk8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        tk8 tk8Var = this.a;
        tk8Var.getClass();
        if (tk8.s(routeInfo) == null && (o = tk8Var.o(routeInfo)) >= 0) {
            rk8 rk8Var = (rk8) tk8Var.K.get(o);
            String str2 = rk8Var.b;
            CharSequence name = rk8Var.a.getName(tk8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            sy6 sy6Var = new sy6(str2, str);
            tk8Var.u(rk8Var, sy6Var);
            rk8Var.c = sy6Var.b();
            tk8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        tk8 tk8Var = this.a;
        int o = tk8Var.o(routeInfo);
        if (o >= 0) {
            rk8 rk8Var = (rk8) tk8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != rk8Var.c.a.getInt("presentationDisplayId", -1)) {
                ty6 ty6Var = rk8Var.c;
                if (ty6Var != null) {
                    Bundle bundle = new Bundle(ty6Var.a);
                    ArrayList c = ty6Var.c();
                    ArrayList b = ty6Var.b();
                    HashSet a = ty6Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    rk8Var.c = new ty6(bundle);
                    tk8Var.y();
                    return;
                }
                qf6.j("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        tk8 tk8Var = this.a;
        tk8Var.getClass();
        if (tk8.s(routeInfo) == null && (o = tk8Var.o(routeInfo)) >= 0) {
            tk8Var.K.remove(o);
            tk8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        xz6 a;
        tk8 tk8Var = this.a;
        if (routeInfo == tk8Var.s.getSelectedRoute(8388611)) {
            sk8 s = tk8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = tk8Var.o(routeInfo);
            if (o >= 0) {
                t45 t45Var = tk8Var.r;
                String str = ((rk8) tk8Var.K.get(o)).b;
                t45Var.a.removeMessages(262);
                wz6 d = t45Var.d(t45Var.s);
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
        tk8 tk8Var = this.a;
        tk8Var.getClass();
        if (tk8.s(routeInfo) == null && (o = tk8Var.o(routeInfo)) >= 0) {
            rk8 rk8Var = (rk8) tk8Var.K.get(o);
            int volume = routeInfo.getVolume();
            if (volume != rk8Var.c.a.getInt("volume")) {
                ty6 ty6Var = rk8Var.c;
                if (ty6Var != null) {
                    Bundle bundle = new Bundle(ty6Var.a);
                    ArrayList c = ty6Var.c();
                    ArrayList b = ty6Var.b();
                    HashSet a = ty6Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    rk8Var.c = new ty6(bundle);
                    tk8Var.y();
                    return;
                }
                qf6.j("descriptor must not be null");
            }
        }
    }
}
