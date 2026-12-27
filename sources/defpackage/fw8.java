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
public class fw8 extends e97 implements r97 {
    public static final ArrayList M;
    public static final ArrayList N;
    public int H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    public final pb5 r;
    public final MediaRouter s;
    public final q97 w;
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

    public fw8(Context context, pb5 pb5Var) {
        super(context, new kc5(new ComponentName("android", fw8.class.getName()), (byte) 10));
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.r = pb5Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new q97(this);
        this.x = t97.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static ew8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof ew8) {
            return (ew8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.J;
        q97 q97Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(q97Var);
        }
        this.J = true;
        mediaRouter.addCallback(this.H, q97Var, (this.I ? 1 : 0) | 2);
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

    public void C(ew8 ew8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = ew8Var.b;
        l97 l97Var = ew8Var.a;
        userRouteInfo.setName(l97Var.d);
        userRouteInfo.setPlaybackType(l97Var.l);
        userRouteInfo.setPlaybackStream(l97Var.m);
        userRouteInfo.setVolume(l97Var.p);
        userRouteInfo.setVolumeMax(l97Var.q);
        if (l97Var.e() && !n97.g()) {
            i = 0;
        } else {
            i = l97Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(l97Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        ew8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        ew8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final d97 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new cw8(((dw8) this.K.get(p)).a);
        }
        return null;
    }

    @Override
    public final void f(j87 j87Var) {
        boolean z;
        int i = 0;
        if (j87Var != null) {
            j87Var.a();
            ArrayList c = j87Var.b.c();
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
            z = j87Var.b();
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
        dw8 dw8Var = new dw8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        g87 g87Var = new g87(format, str3);
        u(dw8Var, g87Var);
        dw8Var.c = g87Var.b();
        this.K.add(dw8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((dw8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((dw8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(l97 l97Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ew8) arrayList.get(i)).a == l97Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(dw8 dw8Var) {
        return dw8Var.a.isConnecting();
    }

    public void u(dw8 dw8Var, g87 g87Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = dw8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            g87Var.a(M);
        }
        if ((supportedTypes & 2) != 0) {
            g87Var.a(N);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = g87Var.a;
        Bundle bundle2 = g87Var.a;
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
        if (t(dw8Var)) {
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

    public final void v(l97 l97Var) {
        e97 c = l97Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            ew8 ew8Var = new ew8(l97Var, createUserRoute);
            createUserRoute.setTag(ew8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(ew8Var);
            this.L.add(ew8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((dw8) this.K.get(o)).b.equals(l97Var.b)) {
            l97Var.l();
        }
    }

    public final void w(l97 l97Var) {
        int q;
        if (l97Var.c() != this && (q = q(l97Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((ew8) this.L.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(l97 l97Var) {
        if (l97Var.g()) {
            if (l97Var.c() != this) {
                int q = q(l97Var);
                if (q >= 0) {
                    z(((ew8) this.L.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(l97Var.b);
            if (p >= 0) {
                z(((dw8) this.K.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.K;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            h87 h87Var = ((dw8) arrayList2.get(i)).c;
            if (h87Var != null) {
                if (!arrayList.contains(h87Var)) {
                    arrayList.add(h87Var);
                } else {
                    po6.j("route descriptor already added");
                    return;
                }
            } else {
                po6.j("route must not be null");
                return;
            }
        }
        g(new xw4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
