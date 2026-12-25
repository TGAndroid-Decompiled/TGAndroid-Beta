package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class j97 extends MediaRouter.Callback {
    public final kv8 a;

    public j97(kv8 kv8Var) {
        this.a = kv8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        kv8 kv8Var = this.a;
        if (kv8Var.n(routeInfo)) {
            kv8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        kv8 kv8Var = this.a;
        kv8Var.getClass();
        if (kv8.s(routeInfo) == null && (o = kv8Var.o(routeInfo)) >= 0) {
            iv8 iv8Var = (iv8) kv8Var.K.get(o);
            String str2 = iv8Var.b;
            CharSequence name = iv8Var.a.getName(kv8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            y77 y77Var = new y77(str2, str);
            kv8Var.u(iv8Var, y77Var);
            iv8Var.c = y77Var.b();
            kv8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        kv8 kv8Var = this.a;
        int o = kv8Var.o(routeInfo);
        if (o >= 0) {
            iv8 iv8Var = (iv8) kv8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != iv8Var.c.a.getInt("presentationDisplayId", -1)) {
                z77 z77Var = iv8Var.c;
                if (z77Var != null) {
                    Bundle bundle = new Bundle(z77Var.a);
                    ArrayList c = z77Var.c();
                    ArrayList b = z77Var.b();
                    HashSet a = z77Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    iv8Var.c = new z77(bundle);
                    kv8Var.y();
                    return;
                }
                to6.k("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        kv8 kv8Var = this.a;
        kv8Var.getClass();
        if (kv8.s(routeInfo) == null && (o = kv8Var.o(routeInfo)) >= 0) {
            kv8Var.K.remove(o);
            kv8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        e97 a;
        kv8 kv8Var = this.a;
        if (routeInfo == kv8Var.s.getSelectedRoute(8388611)) {
            jv8 s = kv8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = kv8Var.o(routeInfo);
            if (o >= 0) {
                sb5 sb5Var = kv8Var.r;
                String str = ((iv8) kv8Var.K.get(o)).b;
                sb5Var.a.removeMessages(262);
                d97 d = sb5Var.d(sb5Var.s);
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
        kv8 kv8Var = this.a;
        kv8Var.getClass();
        if (kv8.s(routeInfo) == null && (o = kv8Var.o(routeInfo)) >= 0) {
            iv8 iv8Var = (iv8) kv8Var.K.get(o);
            int volume = routeInfo.getVolume();
            if (volume != iv8Var.c.a.getInt("volume")) {
                z77 z77Var = iv8Var.c;
                if (z77Var != null) {
                    Bundle bundle = new Bundle(z77Var.a);
                    ArrayList c = z77Var.c();
                    ArrayList b = z77Var.b();
                    HashSet a = z77Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    iv8Var.c = new z77(bundle);
                    kv8Var.y();
                    return;
                }
                to6.k("descriptor must not be null");
            }
        }
    }
}
