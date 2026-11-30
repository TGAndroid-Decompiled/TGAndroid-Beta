package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class ty6 extends MediaRouter.Callback {
    public final ui8 a;

    public ty6(ui8 ui8Var) {
        this.a = ui8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        ui8 ui8Var = this.a;
        if (ui8Var.n(routeInfo)) {
            ui8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        ui8 ui8Var = this.a;
        ui8Var.getClass();
        if (ui8.s(routeInfo) == null && (o = ui8Var.o(routeInfo)) >= 0) {
            si8 si8Var = (si8) ui8Var.H.get(o);
            String str2 = si8Var.b;
            CharSequence name = si8Var.a.getName(ui8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            jx6 jx6Var = new jx6(str2, str);
            ui8Var.u(si8Var, jx6Var);
            si8Var.c = jx6Var.b();
            ui8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        ui8 ui8Var = this.a;
        int o = ui8Var.o(routeInfo);
        if (o >= 0) {
            si8 si8Var = (si8) ui8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != si8Var.c.a.getInt("presentationDisplayId", -1)) {
                kx6 kx6Var = si8Var.c;
                if (kx6Var != null) {
                    Bundle bundle = new Bundle(kx6Var.a);
                    ArrayList c = kx6Var.c();
                    ArrayList b = kx6Var.b();
                    HashSet a = kx6Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    si8Var.c = new kx6(bundle);
                    ui8Var.y();
                    return;
                }
                wd6.i("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        ui8 ui8Var = this.a;
        ui8Var.getClass();
        if (ui8.s(routeInfo) == null && (o = ui8Var.o(routeInfo)) >= 0) {
            ui8Var.H.remove(o);
            ui8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        oy6 a;
        ui8 ui8Var = this.a;
        if (routeInfo == ui8Var.s.getSelectedRoute(8388611)) {
            ti8 s = ui8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = ui8Var.o(routeInfo);
            if (o >= 0) {
                s15 s15Var = ui8Var.r;
                String str = ((si8) ui8Var.H.get(o)).b;
                s15Var.a.removeMessages(262);
                ny6 d = s15Var.d(s15Var.s);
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
        ui8 ui8Var = this.a;
        ui8Var.getClass();
        if (ui8.s(routeInfo) == null && (o = ui8Var.o(routeInfo)) >= 0) {
            si8 si8Var = (si8) ui8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != si8Var.c.a.getInt("volume")) {
                kx6 kx6Var = si8Var.c;
                if (kx6Var != null) {
                    Bundle bundle = new Bundle(kx6Var.a);
                    ArrayList c = kx6Var.c();
                    ArrayList b = kx6Var.b();
                    HashSet a = kx6Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    si8Var.c = new kx6(bundle);
                    ui8Var.y();
                    return;
                }
                wd6.i("descriptor must not be null");
            }
        }
    }
}
