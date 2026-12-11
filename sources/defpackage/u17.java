package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class u17 extends MediaRouter.Callback {
    public final bn8 a;

    public u17(bn8 bn8Var) {
        this.a = bn8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        bn8 bn8Var = this.a;
        if (bn8Var.n(routeInfo)) {
            bn8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        bn8 bn8Var = this.a;
        bn8Var.getClass();
        if (bn8.s(routeInfo) == null && (o = bn8Var.o(routeInfo)) >= 0) {
            zm8 zm8Var = (zm8) bn8Var.H.get(o);
            String str2 = zm8Var.b;
            CharSequence name = zm8Var.a.getName(bn8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            k07 k07Var = new k07(str2, str);
            bn8Var.u(zm8Var, k07Var);
            zm8Var.c = k07Var.b();
            bn8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        bn8 bn8Var = this.a;
        int o = bn8Var.o(routeInfo);
        if (o >= 0) {
            zm8 zm8Var = (zm8) bn8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != zm8Var.c.a.getInt("presentationDisplayId", -1)) {
                l07 l07Var = zm8Var.c;
                if (l07Var != null) {
                    Bundle bundle = new Bundle(l07Var.a);
                    ArrayList c = l07Var.c();
                    ArrayList b = l07Var.b();
                    HashSet a = l07Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    zm8Var.c = new l07(bundle);
                    bn8Var.y();
                    return;
                }
                ih6.i("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        bn8 bn8Var = this.a;
        bn8Var.getClass();
        if (bn8.s(routeInfo) == null && (o = bn8Var.o(routeInfo)) >= 0) {
            bn8Var.H.remove(o);
            bn8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        p17 a;
        bn8 bn8Var = this.a;
        if (routeInfo == bn8Var.s.getSelectedRoute(8388611)) {
            an8 s = bn8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = bn8Var.o(routeInfo);
            if (o >= 0) {
                e55 e55Var = bn8Var.r;
                String str = ((zm8) bn8Var.H.get(o)).b;
                e55Var.a.removeMessages(262);
                o17 d = e55Var.d(e55Var.s);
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
        bn8 bn8Var = this.a;
        bn8Var.getClass();
        if (bn8.s(routeInfo) == null && (o = bn8Var.o(routeInfo)) >= 0) {
            zm8 zm8Var = (zm8) bn8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != zm8Var.c.a.getInt("volume")) {
                l07 l07Var = zm8Var.c;
                if (l07Var != null) {
                    Bundle bundle = new Bundle(l07Var.a);
                    ArrayList c = l07Var.c();
                    ArrayList b = l07Var.b();
                    HashSet a = l07Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    zm8Var.c = new l07(bundle);
                    bn8Var.y();
                    return;
                }
                ih6.i("descriptor must not be null");
            }
        }
    }
}
