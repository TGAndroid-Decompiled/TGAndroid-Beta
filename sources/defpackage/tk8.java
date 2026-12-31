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
public class tk8 extends qz6 implements d07 {
    public static final ArrayList M;
    public static final ArrayList N;
    public int H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    public final t45 r;
    public final MediaRouter s;
    public final c07 w;
    public final MediaRouter.VolumeCallback x;
    public final MediaRouter.RouteCategory y;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        M = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        N = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public tk8(Context context, t45 t45Var) {
        super(context, new lh3(new ComponentName("android", tk8.class.getName()), (byte) 24));
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.r = t45Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new c07(this);
        this.x = f07.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static sk8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof sk8) {
            return (sk8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.J;
        c07 c07Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(c07Var);
        }
        this.J = true;
        mediaRouter.addCallback(this.H, c07Var, (this.I ? 1 : 0) | 2);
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

    public void C(sk8 sk8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = sk8Var.b;
        xz6 xz6Var = sk8Var.a;
        userRouteInfo.setName(xz6Var.d);
        userRouteInfo.setPlaybackType(xz6Var.l);
        userRouteInfo.setPlaybackStream(xz6Var.m);
        userRouteInfo.setVolume(xz6Var.p);
        userRouteInfo.setVolumeMax(xz6Var.q);
        if (xz6Var.e() && !zz6.g()) {
            i = 0;
        } else {
            i = xz6Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(xz6Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        sk8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        sk8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final pz6 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new qk8(((rk8) this.K.get(p)).a);
        }
        return null;
    }

    @Override
    public final void f(vy6 vy6Var) {
        boolean z;
        int i = 0;
        if (vy6Var != null) {
            vy6Var.a();
            ArrayList c = vy6Var.b.c();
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
            z = vy6Var.b();
            i = i2;
        } else {
            z = false;
        }
        if (this.H == i && this.I == z) {
            return;
        }
        this.H = i;
        this.I = z;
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
        rk8 rk8Var = new rk8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        sy6 sy6Var = new sy6(format, str3);
        u(rk8Var, sy6Var);
        rk8Var.c = sy6Var.b();
        this.K.add(rk8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((rk8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((rk8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(xz6 xz6Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((sk8) arrayList.get(i)).a == xz6Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(rk8 rk8Var) {
        return rk8Var.a.isConnecting();
    }

    public void u(rk8 rk8Var, sy6 sy6Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = rk8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            sy6Var.a(M);
        }
        if ((supportedTypes & 2) != 0) {
            sy6Var.a(N);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = sy6Var.a;
        Bundle bundle2 = sy6Var.a;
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
        if (t(rk8Var)) {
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

    public final void v(xz6 xz6Var) {
        qz6 c = xz6Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            sk8 sk8Var = new sk8(xz6Var, createUserRoute);
            createUserRoute.setTag(sk8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(sk8Var);
            this.L.add(sk8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((rk8) this.K.get(o)).b.equals(xz6Var.b)) {
            xz6Var.l();
        }
    }

    public final void w(xz6 xz6Var) {
        int q;
        if (xz6Var.c() != this && (q = q(xz6Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((sk8) this.L.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(xz6 xz6Var) {
        if (xz6Var.g()) {
            if (xz6Var.c() != this) {
                int q = q(xz6Var);
                if (q >= 0) {
                    z(((sk8) this.L.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(xz6Var.b);
            if (p >= 0) {
                z(((rk8) this.K.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.K;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            ty6 ty6Var = ((rk8) arrayList2.get(i)).c;
            if (ty6Var != null) {
                if (!arrayList.contains(ty6Var)) {
                    arrayList.add(ty6Var);
                } else {
                    qf6.j("route descriptor already added");
                    return;
                }
            } else {
                qf6.j("route must not be null");
                return;
            }
        }
        g(new lq4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
