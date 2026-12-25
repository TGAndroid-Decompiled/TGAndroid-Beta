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
public class kv8 extends w87 implements k97 {
    public static final ArrayList M;
    public static final ArrayList N;
    public int H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    public final sb5 r;
    public final MediaRouter s;
    public final j97 w;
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

    public kv8(Context context, sb5 sb5Var) {
        super(context, new jo4(new ComponentName("android", kv8.class.getName()), (byte) 19));
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.r = sb5Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new j97(this);
        this.x = m97.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static jv8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof jv8) {
            return (jv8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.J;
        j97 j97Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(j97Var);
        }
        this.J = true;
        mediaRouter.addCallback(this.H, j97Var, (this.I ? 1 : 0) | 2);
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

    public void C(jv8 jv8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = jv8Var.b;
        e97 e97Var = jv8Var.a;
        userRouteInfo.setName(e97Var.d);
        userRouteInfo.setPlaybackType(e97Var.l);
        userRouteInfo.setPlaybackStream(e97Var.m);
        userRouteInfo.setVolume(e97Var.p);
        userRouteInfo.setVolumeMax(e97Var.q);
        if (e97Var.e() && !g97.g()) {
            i = 0;
        } else {
            i = e97Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(e97Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        jv8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        jv8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final v87 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new hv8(((iv8) this.K.get(p)).a);
        }
        return null;
    }

    @Override
    public final void f(b87 b87Var) {
        boolean z;
        int i = 0;
        if (b87Var != null) {
            b87Var.a();
            ArrayList c = b87Var.b.c();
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
            z = b87Var.b();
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
        iv8 iv8Var = new iv8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        y77 y77Var = new y77(format, str3);
        u(iv8Var, y77Var);
        iv8Var.c = y77Var.b();
        this.K.add(iv8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((iv8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((iv8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(e97 e97Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((jv8) arrayList.get(i)).a == e97Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(iv8 iv8Var) {
        return iv8Var.a.isConnecting();
    }

    public void u(iv8 iv8Var, y77 y77Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = iv8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            y77Var.a(M);
        }
        if ((supportedTypes & 2) != 0) {
            y77Var.a(N);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = y77Var.a;
        Bundle bundle2 = y77Var.a;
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
        if (t(iv8Var)) {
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

    public final void v(e97 e97Var) {
        w87 c = e97Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            jv8 jv8Var = new jv8(e97Var, createUserRoute);
            createUserRoute.setTag(jv8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(jv8Var);
            this.L.add(jv8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((iv8) this.K.get(o)).b.equals(e97Var.b)) {
            e97Var.l();
        }
    }

    public final void w(e97 e97Var) {
        int q;
        if (e97Var.c() != this && (q = q(e97Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((jv8) this.L.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(e97 e97Var) {
        if (e97Var.g()) {
            if (e97Var.c() != this) {
                int q = q(e97Var);
                if (q >= 0) {
                    z(((jv8) this.L.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(e97Var.b);
            if (p >= 0) {
                z(((iv8) this.K.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.K;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            z77 z77Var = ((iv8) arrayList2.get(i)).c;
            if (z77Var != null) {
                if (!arrayList.contains(z77Var)) {
                    arrayList.add(z77Var);
                } else {
                    to6.k("route descriptor already added");
                    return;
                }
            } else {
                to6.k("route must not be null");
                return;
            }
        }
        g(new bx4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
