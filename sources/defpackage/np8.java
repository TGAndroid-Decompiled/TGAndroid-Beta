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
public class np8 extends n37 implements b47 {
    public static final ArrayList M;
    public static final ArrayList N;
    public int H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    public final n75 r;
    public final MediaRouter s;
    public final a47 w;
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

    public np8(Context context, n75 n75Var) {
        super(context, new zd3(new ComponentName("android", np8.class.getName()), (byte) 29));
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.r = n75Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new a47(this);
        this.x = d47.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static mp8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof mp8) {
            return (mp8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.J;
        a47 a47Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(a47Var);
        }
        this.J = true;
        mediaRouter.addCallback(this.H, a47Var, (this.I ? 1 : 0) | 2);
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

    public void C(mp8 mp8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = mp8Var.b;
        v37 v37Var = mp8Var.a;
        userRouteInfo.setName(v37Var.d);
        userRouteInfo.setPlaybackType(v37Var.l);
        userRouteInfo.setPlaybackStream(v37Var.m);
        userRouteInfo.setVolume(v37Var.p);
        userRouteInfo.setVolumeMax(v37Var.q);
        if (v37Var.e() && !x37.g()) {
            i = 0;
        } else {
            i = v37Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(v37Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        mp8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        mp8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final m37 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new kp8(((lp8) this.K.get(p)).a);
        }
        return null;
    }

    @Override
    public final void f(s27 s27Var) {
        boolean z;
        int i = 0;
        if (s27Var != null) {
            s27Var.a();
            ArrayList c = s27Var.b.c();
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
            z = s27Var.b();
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
        lp8 lp8Var = new lp8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        p27 p27Var = new p27(format, str3);
        u(lp8Var, p27Var);
        lp8Var.c = p27Var.b();
        this.K.add(lp8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((lp8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((lp8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(v37 v37Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((mp8) arrayList.get(i)).a == v37Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(lp8 lp8Var) {
        return lp8Var.a.isConnecting();
    }

    public void u(lp8 lp8Var, p27 p27Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = lp8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            p27Var.a(M);
        }
        if ((supportedTypes & 2) != 0) {
            p27Var.a(N);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = p27Var.a;
        Bundle bundle2 = p27Var.a;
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
        if (t(lp8Var)) {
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

    public final void v(v37 v37Var) {
        n37 c = v37Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            mp8 mp8Var = new mp8(v37Var, createUserRoute);
            createUserRoute.setTag(mp8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(mp8Var);
            this.L.add(mp8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((lp8) this.K.get(o)).b.equals(v37Var.b)) {
            v37Var.l();
        }
    }

    public final void w(v37 v37Var) {
        int q;
        if (v37Var.c() != this && (q = q(v37Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((mp8) this.L.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(v37 v37Var) {
        if (v37Var.g()) {
            if (v37Var.c() != this) {
                int q = q(v37Var);
                if (q >= 0) {
                    z(((mp8) this.L.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(v37Var.b);
            if (p >= 0) {
                z(((lp8) this.K.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.K;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            q27 q27Var = ((lp8) arrayList2.get(i)).c;
            if (q27Var != null) {
                if (!arrayList.contains(q27Var)) {
                    arrayList.add(q27Var);
                } else {
                    ej6.j("route descriptor already added");
                    return;
                }
            } else {
                ej6.j("route must not be null");
                return;
            }
        }
        g(new zs4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
