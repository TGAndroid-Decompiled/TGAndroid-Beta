package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class u27 extends MediaRouter.Callback {
    public final ho8 a;

    public u27(ho8 ho8Var) {
        this.a = ho8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        ho8 ho8Var = this.a;
        if (ho8Var.n(routeInfo)) {
            ho8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        ho8 ho8Var = this.a;
        ho8Var.getClass();
        if (ho8.s(routeInfo) == null && (o = ho8Var.o(routeInfo)) >= 0) {
            fo8 fo8Var = (fo8) ho8Var.H.get(o);
            String str2 = fo8Var.b;
            CharSequence name = fo8Var.a.getName(ho8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            k17 k17Var = new k17(str2, str);
            ho8Var.u(fo8Var, k17Var);
            fo8Var.c = k17Var.b();
            ho8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        ho8 ho8Var = this.a;
        int o = ho8Var.o(routeInfo);
        if (o >= 0) {
            fo8 fo8Var = (fo8) ho8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != fo8Var.c.a.getInt("presentationDisplayId", -1)) {
                l17 l17Var = fo8Var.c;
                if (l17Var != null) {
                    Bundle bundle = new Bundle(l17Var.a);
                    ArrayList c = l17Var.c();
                    ArrayList b = l17Var.b();
                    HashSet a = l17Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    fo8Var.c = new l17(bundle);
                    ho8Var.y();
                    return;
                }
                ji6.j("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        ho8 ho8Var = this.a;
        ho8Var.getClass();
        if (ho8.s(routeInfo) == null && (o = ho8Var.o(routeInfo)) >= 0) {
            ho8Var.H.remove(o);
            ho8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        p27 a;
        ho8 ho8Var = this.a;
        if (routeInfo == ho8Var.s.getSelectedRoute(8388611)) {
            go8 s = ho8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = ho8Var.o(routeInfo);
            if (o >= 0) {
                y55 y55Var = ho8Var.r;
                String str = ((fo8) ho8Var.H.get(o)).b;
                y55Var.a.removeMessages(262);
                o27 d = y55Var.d(y55Var.s);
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
        ho8 ho8Var = this.a;
        ho8Var.getClass();
        if (ho8.s(routeInfo) == null && (o = ho8Var.o(routeInfo)) >= 0) {
            fo8 fo8Var = (fo8) ho8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != fo8Var.c.a.getInt("volume")) {
                l17 l17Var = fo8Var.c;
                if (l17Var != null) {
                    Bundle bundle = new Bundle(l17Var.a);
                    ArrayList c = l17Var.c();
                    ArrayList b = l17Var.b();
                    HashSet a = l17Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    fo8Var.c = new l17(bundle);
                    ho8Var.y();
                    return;
                }
                ji6.j("descriptor must not be null");
            }
        }
    }
}
