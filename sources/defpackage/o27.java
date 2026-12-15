package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class o27 extends MediaRouter.Callback {
    public final bo8 a;

    public o27(bo8 bo8Var) {
        this.a = bo8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        bo8 bo8Var = this.a;
        if (bo8Var.n(routeInfo)) {
            bo8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        bo8 bo8Var = this.a;
        bo8Var.getClass();
        if (bo8.s(routeInfo) == null && (o = bo8Var.o(routeInfo)) >= 0) {
            zn8 zn8Var = (zn8) bo8Var.H.get(o);
            String str2 = zn8Var.b;
            CharSequence name = zn8Var.a.getName(bo8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            e17 e17Var = new e17(str2, str);
            bo8Var.u(zn8Var, e17Var);
            zn8Var.c = e17Var.b();
            bo8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        bo8 bo8Var = this.a;
        int o = bo8Var.o(routeInfo);
        if (o >= 0) {
            zn8 zn8Var = (zn8) bo8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != zn8Var.c.a.getInt("presentationDisplayId", -1)) {
                f17 f17Var = zn8Var.c;
                if (f17Var != null) {
                    Bundle bundle = new Bundle(f17Var.a);
                    ArrayList c = f17Var.c();
                    ArrayList b = f17Var.b();
                    HashSet a = f17Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    zn8Var.c = new f17(bundle);
                    bo8Var.y();
                    return;
                }
                ei6.j("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        bo8 bo8Var = this.a;
        bo8Var.getClass();
        if (bo8.s(routeInfo) == null && (o = bo8Var.o(routeInfo)) >= 0) {
            bo8Var.H.remove(o);
            bo8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        j27 a;
        bo8 bo8Var = this.a;
        if (routeInfo == bo8Var.s.getSelectedRoute(8388611)) {
            ao8 s = bo8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = bo8Var.o(routeInfo);
            if (o >= 0) {
                t55 t55Var = bo8Var.r;
                String str = ((zn8) bo8Var.H.get(o)).b;
                t55Var.a.removeMessages(262);
                i27 d = t55Var.d(t55Var.s);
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
        bo8 bo8Var = this.a;
        bo8Var.getClass();
        if (bo8.s(routeInfo) == null && (o = bo8Var.o(routeInfo)) >= 0) {
            zn8 zn8Var = (zn8) bo8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != zn8Var.c.a.getInt("volume")) {
                f17 f17Var = zn8Var.c;
                if (f17Var != null) {
                    Bundle bundle = new Bundle(f17Var.a);
                    ArrayList c = f17Var.c();
                    ArrayList b = f17Var.b();
                    HashSet a = f17Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    zn8Var.c = new f17(bundle);
                    bo8Var.y();
                    return;
                }
                ei6.j("descriptor must not be null");
            }
        }
    }
}
