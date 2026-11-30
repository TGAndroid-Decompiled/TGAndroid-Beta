package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class sx6 extends MediaRouter.Callback {
    public final mh8 a;

    public sx6(mh8 mh8Var) {
        this.a = mh8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        mh8 mh8Var = this.a;
        if (mh8Var.n(routeInfo)) {
            mh8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        mh8 mh8Var = this.a;
        mh8Var.getClass();
        if (mh8.s(routeInfo) == null && (o = mh8Var.o(routeInfo)) >= 0) {
            kh8 kh8Var = (kh8) mh8Var.H.get(o);
            String str2 = kh8Var.b;
            CharSequence name = kh8Var.a.getName(mh8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            hw6 hw6Var = new hw6(str2, str);
            mh8Var.u(kh8Var, hw6Var);
            kh8Var.c = hw6Var.b();
            mh8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        mh8 mh8Var = this.a;
        int o = mh8Var.o(routeInfo);
        if (o >= 0) {
            kh8 kh8Var = (kh8) mh8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != kh8Var.c.a.getInt("presentationDisplayId", -1)) {
                iw6 iw6Var = kh8Var.c;
                if (iw6Var != null) {
                    Bundle bundle = new Bundle(iw6Var.a);
                    ArrayList c = iw6Var.c();
                    ArrayList b = iw6Var.b();
                    HashSet a = iw6Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    kh8Var.c = new iw6(bundle);
                    mh8Var.y();
                    return;
                }
                kr5.i("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        mh8 mh8Var = this.a;
        mh8Var.getClass();
        if (mh8.s(routeInfo) == null && (o = mh8Var.o(routeInfo)) >= 0) {
            mh8Var.H.remove(o);
            mh8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        nx6 a;
        mh8 mh8Var = this.a;
        if (routeInfo == mh8Var.s.getSelectedRoute(8388611)) {
            lh8 s = mh8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = mh8Var.o(routeInfo);
            if (o >= 0) {
                x05 x05Var = mh8Var.r;
                String str = ((kh8) mh8Var.H.get(o)).b;
                x05Var.a.removeMessages(262);
                mx6 d = x05Var.d(x05Var.s);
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
        mh8 mh8Var = this.a;
        mh8Var.getClass();
        if (mh8.s(routeInfo) == null && (o = mh8Var.o(routeInfo)) >= 0) {
            kh8 kh8Var = (kh8) mh8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != kh8Var.c.a.getInt("volume")) {
                iw6 iw6Var = kh8Var.c;
                if (iw6Var != null) {
                    Bundle bundle = new Bundle(iw6Var.a);
                    ArrayList c = iw6Var.c();
                    ArrayList b = iw6Var.b();
                    HashSet a = iw6Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    kh8Var.c = new iw6(bundle);
                    mh8Var.y();
                    return;
                }
                kr5.i("descriptor must not be null");
            }
        }
    }
}
