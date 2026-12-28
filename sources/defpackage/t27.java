package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class t27 extends MediaRouter.Callback {
    public final vn8 a;

    public t27(vn8 vn8Var) {
        this.a = vn8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        vn8 vn8Var = this.a;
        if (vn8Var.n(routeInfo)) {
            vn8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        vn8 vn8Var = this.a;
        vn8Var.getClass();
        if (vn8.s(routeInfo) == null && (o = vn8Var.o(routeInfo)) >= 0) {
            tn8 tn8Var = (tn8) vn8Var.K.get(o);
            String str2 = tn8Var.b;
            CharSequence name = tn8Var.a.getName(vn8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            i17 i17Var = new i17(str2, str);
            vn8Var.u(tn8Var, i17Var);
            tn8Var.c = i17Var.b();
            vn8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        vn8 vn8Var = this.a;
        int o = vn8Var.o(routeInfo);
        if (o >= 0) {
            tn8 tn8Var = (tn8) vn8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != tn8Var.c.a.getInt("presentationDisplayId", -1)) {
                j17 j17Var = tn8Var.c;
                if (j17Var != null) {
                    Bundle bundle = new Bundle(j17Var.a);
                    ArrayList c = j17Var.c();
                    ArrayList b = j17Var.b();
                    HashSet a = j17Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    tn8Var.c = new j17(bundle);
                    vn8Var.y();
                    return;
                }
                ji6.l("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        vn8 vn8Var = this.a;
        vn8Var.getClass();
        if (vn8.s(routeInfo) == null && (o = vn8Var.o(routeInfo)) >= 0) {
            vn8Var.K.remove(o);
            vn8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        o27 a;
        vn8 vn8Var = this.a;
        if (routeInfo == vn8Var.s.getSelectedRoute(8388611)) {
            un8 s = vn8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = vn8Var.o(routeInfo);
            if (o >= 0) {
                m75 m75Var = vn8Var.r;
                String str = ((tn8) vn8Var.K.get(o)).b;
                m75Var.a.removeMessages(262);
                n27 d = m75Var.d(m75Var.s);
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
        vn8 vn8Var = this.a;
        vn8Var.getClass();
        if (vn8.s(routeInfo) == null && (o = vn8Var.o(routeInfo)) >= 0) {
            tn8 tn8Var = (tn8) vn8Var.K.get(o);
            int volume = routeInfo.getVolume();
            if (volume != tn8Var.c.a.getInt("volume")) {
                j17 j17Var = tn8Var.c;
                if (j17Var != null) {
                    Bundle bundle = new Bundle(j17Var.a);
                    ArrayList c = j17Var.c();
                    ArrayList b = j17Var.b();
                    HashSet a = j17Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    tn8Var.c = new j17(bundle);
                    vn8Var.y();
                    return;
                }
                ji6.l("descriptor must not be null");
            }
        }
    }
}
