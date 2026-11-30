package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaRouter;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import java.util.ArrayList;
import java.util.Locale;
public class mh8 extends fx6 implements tx6 {
    public static final ArrayList J;
    public static final ArrayList K;
    public int E;
    public boolean F;
    public boolean G;
    public final ArrayList H;
    public final ArrayList I;
    public final x05 r;
    public final MediaRouter s;
    public final sx6 w;
    public final MediaRouter.VolumeCallback x;
    public final MediaRouter.RouteCategory y;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        J = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        K = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public mh8(Context context, x05 x05Var) {
        super(context, new ui4(new ComponentName("android", mh8.class.getName()), (byte) 15));
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.r = x05Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new sx6(this);
        this.x = vx6.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static lh8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof lh8) {
            return (lh8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.G;
        sx6 sx6Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(sx6Var);
        }
        this.G = true;
        mediaRouter.addCallback(this.E, sx6Var, (this.F ? 1 : 0) | 2);
    }

    public final void B() {
        A();
        MediaRouter mediaRouter = this.s;
        int routeCount = mediaRouter.getRouteCount();
        ArrayList arrayList = new ArrayList(routeCount);
        boolean z = false;
        for (int i = 0; i < routeCount; i++) {
            arrayList.add(mediaRouter.getRouteAt(i));
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            z |= n((MediaRouter.RouteInfo) obj);
        }
        if (z) {
            y();
        }
    }

    public void C(lh8 lh8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = lh8Var.b;
        nx6 nx6Var = lh8Var.a;
        userRouteInfo.setName(nx6Var.d);
        userRouteInfo.setPlaybackType(nx6Var.l);
        userRouteInfo.setPlaybackStream(nx6Var.m);
        userRouteInfo.setVolume(nx6Var.p);
        userRouteInfo.setVolumeMax(nx6Var.q);
        if (nx6Var.e() && !px6.g()) {
            i = 0;
        } else {
            i = nx6Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(nx6Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        lh8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        lh8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final ex6 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new jh8(((kh8) this.H.get(p)).a);
        }
        return null;
    }

    @Override
    public final void f(kw6 kw6Var) {
        boolean z;
        int i = 0;
        if (kw6Var != null) {
            kw6Var.a();
            ArrayList c = kw6Var.b.c();
            int size = c.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) c.get(i);
                if (str.equals("android.media.intent.category.LIVE_AUDIO")) {
                    i2 |= 1;
                } else if (str.equals("android.media.intent.category.LIVE_VIDEO")) {
                    i2 |= 2;
                } else {
                    i2 |= 8388608;
                }
                i++;
            }
            z = kw6Var.b();
            i = i2;
        } else {
            z = false;
        }
        if (this.E == i && this.F == z) {
            return;
        }
        this.E = i;
        this.F = z;
        B();
    }

    public final boolean n(MediaRouter.RouteInfo routeInfo) {
        String str;
        String format;
        String str2;
        if (s(routeInfo) != null || o(routeInfo) >= 0) {
            return false;
        }
        MediaRouter.RouteInfo r = r();
        String str3 = "";
        Context context = this.a;
        if (r == routeInfo) {
            format = "DEFAULT_ROUTE";
        } else {
            Locale locale = Locale.US;
            CharSequence name = routeInfo.getName(context);
            if (name == null) {
                str = "";
            } else {
                str = name.toString();
            }
            format = String.format(locale, "ROUTE_%08x", Integer.valueOf(str.hashCode()));
        }
        if (p(format) >= 0) {
            int i = 2;
            while (true) {
                Locale locale2 = Locale.US;
                str2 = format + "_" + i;
                if (p(str2) < 0) {
                    break;
                }
                i++;
            }
            format = str2;
        }
        kh8 kh8Var = new kh8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        hw6 hw6Var = new hw6(format, str3);
        u(kh8Var, hw6Var);
        kh8Var.c = hw6Var.b();
        this.H.add(kh8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((kh8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((kh8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(nx6 nx6Var) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((lh8) arrayList.get(i)).a == nx6Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(kh8 kh8Var) {
        return kh8Var.a.isConnecting();
    }

    public void u(kh8 kh8Var, hw6 hw6Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = kh8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            hw6Var.a(J);
        }
        if ((supportedTypes & 2) != 0) {
            hw6Var.a(K);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = hw6Var.a;
        Bundle bundle2 = hw6Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle2.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle2.putInt("volume", routeInfo.getVolume());
        bundle2.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle2.putInt("volumeHandling", routeInfo.getVolumeHandling());
        if ((supportedTypes & 8388608) == 0) {
            z = true;
        } else {
            z = false;
        }
        bundle2.putBoolean("isSystemRoute", z);
        if (!routeInfo.isEnabled()) {
            bundle2.putBoolean("enabled", false);
        }
        if (t(kh8Var)) {
            bundle2.putInt("connectionState", 1);
        }
        Display presentationDisplay = routeInfo.getPresentationDisplay();
        if (presentationDisplay != null) {
            bundle2.putInt("presentationDisplayId", presentationDisplay.getDisplayId());
        }
        CharSequence description = routeInfo.getDescription();
        if (description != null) {
            bundle2.putString("status", description.toString());
        }
    }

    public final void v(nx6 nx6Var) {
        fx6 c = nx6Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            lh8 lh8Var = new lh8(nx6Var, createUserRoute);
            createUserRoute.setTag(lh8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(lh8Var);
            this.I.add(lh8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((kh8) this.H.get(o)).b.equals(nx6Var.b)) {
            nx6Var.l();
        }
    }

    public final void w(nx6 nx6Var) {
        int q;
        if (nx6Var.c() != this && (q = q(nx6Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((lh8) this.I.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(nx6 nx6Var) {
        if (nx6Var.g()) {
            if (nx6Var.c() != this) {
                int q = q(nx6Var);
                if (q >= 0) {
                    z(((lh8) this.I.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(nx6Var.b);
            if (p >= 0) {
                z(((kh8) this.H.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.H;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            iw6 iw6Var = ((kh8) arrayList2.get(i)).c;
            if (iw6Var != null) {
                if (!arrayList.contains(iw6Var)) {
                    arrayList.add(iw6Var);
                } else {
                    kr5.i("route descriptor already added");
                    return;
                }
            } else {
                kr5.i("route must not be null");
                return;
            }
        }
        g(new dp4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
