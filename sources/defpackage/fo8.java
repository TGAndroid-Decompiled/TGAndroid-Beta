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
public class fo8 extends g27 implements t27 {
    public static final ArrayList J;
    public static final ArrayList K;
    public int E;
    public boolean F;
    public boolean G;
    public final ArrayList H;
    public final ArrayList I;
    public final w55 r;
    public final MediaRouter s;
    public final s27 w;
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

    public fo8(Context context, w55 w55Var) {
        super(context, new yl4(new ComponentName("android", fo8.class.getName()), (byte) 18));
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.r = w55Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new s27(this);
        this.x = v27.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static eo8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof eo8) {
            return (eo8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.G;
        s27 s27Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(s27Var);
        }
        this.G = true;
        mediaRouter.addCallback(this.E, s27Var, (this.F ? 1 : 0) | 2);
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

    public void C(eo8 eo8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = eo8Var.b;
        n27 n27Var = eo8Var.a;
        userRouteInfo.setName(n27Var.d);
        userRouteInfo.setPlaybackType(n27Var.l);
        userRouteInfo.setPlaybackStream(n27Var.m);
        userRouteInfo.setVolume(n27Var.p);
        userRouteInfo.setVolumeMax(n27Var.q);
        if (n27Var.e() && !p27.g()) {
            i = 0;
        } else {
            i = n27Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(n27Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        eo8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        eo8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final f27 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new co8(((do8) this.H.get(p)).a);
        }
        return null;
    }

    @Override
    public final void f(l17 l17Var) {
        boolean z;
        int i = 0;
        if (l17Var != null) {
            l17Var.a();
            ArrayList c = l17Var.b.c();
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
            z = l17Var.b();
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
        do8 do8Var = new do8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        i17 i17Var = new i17(format, str3);
        u(do8Var, i17Var);
        do8Var.c = i17Var.b();
        this.H.add(do8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((do8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((do8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(n27 n27Var) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((eo8) arrayList.get(i)).a == n27Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(do8 do8Var) {
        return do8Var.a.isConnecting();
    }

    public void u(do8 do8Var, i17 i17Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = do8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            i17Var.a(J);
        }
        if ((supportedTypes & 2) != 0) {
            i17Var.a(K);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = i17Var.a;
        Bundle bundle2 = i17Var.a;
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
        if (t(do8Var)) {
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

    public final void v(n27 n27Var) {
        g27 c = n27Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            eo8 eo8Var = new eo8(n27Var, createUserRoute);
            createUserRoute.setTag(eo8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(eo8Var);
            this.I.add(eo8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((do8) this.H.get(o)).b.equals(n27Var.b)) {
            n27Var.l();
        }
    }

    public final void w(n27 n27Var) {
        int q;
        if (n27Var.c() != this && (q = q(n27Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((eo8) this.I.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(n27 n27Var) {
        if (n27Var.g()) {
            if (n27Var.c() != this) {
                int q = q(n27Var);
                if (q >= 0) {
                    z(((eo8) this.I.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(n27Var.b);
            if (p >= 0) {
                z(((do8) this.H.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.H;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            j17 j17Var = ((do8) arrayList2.get(i)).c;
            if (j17Var != null) {
                if (!arrayList.contains(j17Var)) {
                    arrayList.add(j17Var);
                } else {
                    hi6.j("route descriptor already added");
                    return;
                }
            } else {
                hi6.j("route must not be null");
                return;
            }
        }
        g(new ds4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
