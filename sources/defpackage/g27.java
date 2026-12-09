package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class g27 extends MediaRouter.Callback {
    public final ln8 a;

    public g27(ln8 ln8Var) {
        this.a = ln8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        ln8 ln8Var = this.a;
        if (ln8Var.n(routeInfo)) {
            ln8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        ln8 ln8Var = this.a;
        ln8Var.getClass();
        if (ln8.s(routeInfo) == null && (o = ln8Var.o(routeInfo)) >= 0) {
            jn8 jn8Var = (jn8) ln8Var.H.get(o);
            String str2 = jn8Var.b;
            CharSequence name = jn8Var.a.getName(ln8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            w07 w07Var = new w07(str2, str);
            ln8Var.u(jn8Var, w07Var);
            jn8Var.c = w07Var.b();
            ln8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        ln8 ln8Var = this.a;
        int o = ln8Var.o(routeInfo);
        if (o >= 0) {
            jn8 jn8Var = (jn8) ln8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != jn8Var.c.a.getInt("presentationDisplayId", -1)) {
                x07 x07Var = jn8Var.c;
                if (x07Var != null) {
                    Bundle bundle = new Bundle(x07Var.a);
                    ArrayList c = x07Var.c();
                    ArrayList b = x07Var.b();
                    HashSet a = x07Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    jn8Var.c = new x07(bundle);
                    ln8Var.y();
                    return;
                }
                jh6.j("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        ln8 ln8Var = this.a;
        ln8Var.getClass();
        if (ln8.s(routeInfo) == null && (o = ln8Var.o(routeInfo)) >= 0) {
            ln8Var.H.remove(o);
            ln8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        b27 a;
        ln8 ln8Var = this.a;
        if (routeInfo == ln8Var.s.getSelectedRoute(8388611)) {
            kn8 s = ln8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = ln8Var.o(routeInfo);
            if (o >= 0) {
                e55 e55Var = ln8Var.r;
                String str = ((jn8) ln8Var.H.get(o)).b;
                e55Var.a.removeMessages(262);
                a27 d = e55Var.d(e55Var.s);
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
        ln8 ln8Var = this.a;
        ln8Var.getClass();
        if (ln8.s(routeInfo) == null && (o = ln8Var.o(routeInfo)) >= 0) {
            jn8 jn8Var = (jn8) ln8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != jn8Var.c.a.getInt("volume")) {
                x07 x07Var = jn8Var.c;
                if (x07Var != null) {
                    Bundle bundle = new Bundle(x07Var.a);
                    ArrayList c = x07Var.c();
                    ArrayList b = x07Var.b();
                    HashSet a = x07Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    jn8Var.c = new x07(bundle);
                    ln8Var.y();
                    return;
                }
                jh6.j("descriptor must not be null");
            }
        }
    }
}
