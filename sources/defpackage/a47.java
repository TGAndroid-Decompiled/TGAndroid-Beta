package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class a47 extends MediaRouter.Callback {
    public final np8 a;

    public a47(np8 np8Var) {
        this.a = np8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        np8 np8Var = this.a;
        if (np8Var.n(routeInfo)) {
            np8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        np8 np8Var = this.a;
        np8Var.getClass();
        if (np8.s(routeInfo) == null && (o = np8Var.o(routeInfo)) >= 0) {
            lp8 lp8Var = (lp8) np8Var.K.get(o);
            String str2 = lp8Var.b;
            CharSequence name = lp8Var.a.getName(np8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            p27 p27Var = new p27(str2, str);
            np8Var.u(lp8Var, p27Var);
            lp8Var.c = p27Var.b();
            np8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        np8 np8Var = this.a;
        int o = np8Var.o(routeInfo);
        if (o >= 0) {
            lp8 lp8Var = (lp8) np8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != lp8Var.c.a.getInt("presentationDisplayId", -1)) {
                q27 q27Var = lp8Var.c;
                if (q27Var != null) {
                    Bundle bundle = new Bundle(q27Var.a);
                    ArrayList c = q27Var.c();
                    ArrayList b = q27Var.b();
                    HashSet a = q27Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    lp8Var.c = new q27(bundle);
                    np8Var.y();
                    return;
                }
                ej6.j("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        np8 np8Var = this.a;
        np8Var.getClass();
        if (np8.s(routeInfo) == null && (o = np8Var.o(routeInfo)) >= 0) {
            np8Var.K.remove(o);
            np8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        v37 a;
        np8 np8Var = this.a;
        if (routeInfo == np8Var.s.getSelectedRoute(8388611)) {
            mp8 s = np8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = np8Var.o(routeInfo);
            if (o >= 0) {
                n75 n75Var = np8Var.r;
                String str = ((lp8) np8Var.K.get(o)).b;
                n75Var.a.removeMessages(262);
                u37 d = n75Var.d(n75Var.s);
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
        np8 np8Var = this.a;
        np8Var.getClass();
        if (np8.s(routeInfo) == null && (o = np8Var.o(routeInfo)) >= 0) {
            lp8 lp8Var = (lp8) np8Var.K.get(o);
            int volume = routeInfo.getVolume();
            if (volume != lp8Var.c.a.getInt("volume")) {
                q27 q27Var = lp8Var.c;
                if (q27Var != null) {
                    Bundle bundle = new Bundle(q27Var.a);
                    ArrayList c = q27Var.c();
                    ArrayList b = q27Var.b();
                    HashSet a = q27Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    lp8Var.c = new q27(bundle);
                    np8Var.y();
                    return;
                }
                ej6.j("descriptor must not be null");
            }
        }
    }
}
