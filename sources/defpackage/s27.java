package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class s27 extends MediaRouter.Callback {
    public final fo8 a;

    public s27(fo8 fo8Var) {
        this.a = fo8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        fo8 fo8Var = this.a;
        if (fo8Var.n(routeInfo)) {
            fo8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        fo8 fo8Var = this.a;
        fo8Var.getClass();
        if (fo8.s(routeInfo) == null && (o = fo8Var.o(routeInfo)) >= 0) {
            do8 do8Var = (do8) fo8Var.H.get(o);
            String str2 = do8Var.b;
            CharSequence name = do8Var.a.getName(fo8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            i17 i17Var = new i17(str2, str);
            fo8Var.u(do8Var, i17Var);
            do8Var.c = i17Var.b();
            fo8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        fo8 fo8Var = this.a;
        int o = fo8Var.o(routeInfo);
        if (o >= 0) {
            do8 do8Var = (do8) fo8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != do8Var.c.a.getInt("presentationDisplayId", -1)) {
                j17 j17Var = do8Var.c;
                if (j17Var != null) {
                    Bundle bundle = new Bundle(j17Var.a);
                    ArrayList c = j17Var.c();
                    ArrayList b = j17Var.b();
                    HashSet a = j17Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    do8Var.c = new j17(bundle);
                    fo8Var.y();
                    return;
                }
                hi6.j("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        fo8 fo8Var = this.a;
        fo8Var.getClass();
        if (fo8.s(routeInfo) == null && (o = fo8Var.o(routeInfo)) >= 0) {
            fo8Var.H.remove(o);
            fo8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        n27 a;
        fo8 fo8Var = this.a;
        if (routeInfo == fo8Var.s.getSelectedRoute(8388611)) {
            eo8 s = fo8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = fo8Var.o(routeInfo);
            if (o >= 0) {
                w55 w55Var = fo8Var.r;
                String str = ((do8) fo8Var.H.get(o)).b;
                w55Var.a.removeMessages(262);
                m27 d = w55Var.d(w55Var.s);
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
        fo8 fo8Var = this.a;
        fo8Var.getClass();
        if (fo8.s(routeInfo) == null && (o = fo8Var.o(routeInfo)) >= 0) {
            do8 do8Var = (do8) fo8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != do8Var.c.a.getInt("volume")) {
                j17 j17Var = do8Var.c;
                if (j17Var != null) {
                    Bundle bundle = new Bundle(j17Var.a);
                    ArrayList c = j17Var.c();
                    ArrayList b = j17Var.b();
                    HashSet a = j17Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    do8Var.c = new j17(bundle);
                    fo8Var.y();
                    return;
                }
                hi6.j("descriptor must not be null");
            }
        }
    }
}
