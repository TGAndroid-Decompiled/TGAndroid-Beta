package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class q97 extends MediaRouter.Callback {
    public final fw8 a;

    public q97(fw8 fw8Var) {
        this.a = fw8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        fw8 fw8Var = this.a;
        if (fw8Var.n(routeInfo)) {
            fw8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        fw8 fw8Var = this.a;
        fw8Var.getClass();
        if (fw8.s(routeInfo) == null && (o = fw8Var.o(routeInfo)) >= 0) {
            dw8 dw8Var = (dw8) fw8Var.K.get(o);
            String str2 = dw8Var.b;
            CharSequence name = dw8Var.a.getName(fw8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            g87 g87Var = new g87(str2, str);
            fw8Var.u(dw8Var, g87Var);
            dw8Var.c = g87Var.b();
            fw8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        fw8 fw8Var = this.a;
        int o = fw8Var.o(routeInfo);
        if (o >= 0) {
            dw8 dw8Var = (dw8) fw8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != dw8Var.c.a.getInt("presentationDisplayId", -1)) {
                h87 h87Var = dw8Var.c;
                if (h87Var != null) {
                    Bundle bundle = new Bundle(h87Var.a);
                    ArrayList c = h87Var.c();
                    ArrayList b = h87Var.b();
                    HashSet a = h87Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    dw8Var.c = new h87(bundle);
                    fw8Var.y();
                    return;
                }
                po6.j("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        fw8 fw8Var = this.a;
        fw8Var.getClass();
        if (fw8.s(routeInfo) == null && (o = fw8Var.o(routeInfo)) >= 0) {
            fw8Var.K.remove(o);
            fw8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        l97 a;
        fw8 fw8Var = this.a;
        if (routeInfo == fw8Var.s.getSelectedRoute(8388611)) {
            ew8 s = fw8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = fw8Var.o(routeInfo);
            if (o >= 0) {
                pb5 pb5Var = fw8Var.r;
                String str = ((dw8) fw8Var.K.get(o)).b;
                pb5Var.a.removeMessages(262);
                k97 d = pb5Var.d(pb5Var.s);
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
        fw8 fw8Var = this.a;
        fw8Var.getClass();
        if (fw8.s(routeInfo) == null && (o = fw8Var.o(routeInfo)) >= 0) {
            dw8 dw8Var = (dw8) fw8Var.K.get(o);
            int volume = routeInfo.getVolume();
            if (volume != dw8Var.c.a.getInt("volume")) {
                h87 h87Var = dw8Var.c;
                if (h87Var != null) {
                    Bundle bundle = new Bundle(h87Var.a);
                    ArrayList c = h87Var.c();
                    ArrayList b = h87Var.b();
                    HashSet a = h87Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    dw8Var.c = new h87(bundle);
                    fw8Var.y();
                    return;
                }
                po6.j("descriptor must not be null");
            }
        }
    }
}
