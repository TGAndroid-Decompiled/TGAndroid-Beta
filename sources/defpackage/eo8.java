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
public class eo8 extends f27 implements s27 {
    public static final ArrayList J;
    public static final ArrayList K;
    public int E;
    public boolean F;
    public boolean G;
    public final ArrayList H;
    public final ArrayList I;
    public final v55 r;
    public final MediaRouter s;
    public final r27 w;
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

    public eo8(Context context, v55 v55Var) {
        super(context, new xl4(new ComponentName("android", eo8.class.getName()), (byte) 18));
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.r = v55Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new r27(this);
        this.x = u27.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static do8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof do8) {
            return (do8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.G;
        r27 r27Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(r27Var);
        }
        this.G = true;
        mediaRouter.addCallback(this.E, r27Var, (this.F ? 1 : 0) | 2);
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

    public void C(do8 do8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = do8Var.b;
        m27 m27Var = do8Var.a;
        userRouteInfo.setName(m27Var.d);
        userRouteInfo.setPlaybackType(m27Var.l);
        userRouteInfo.setPlaybackStream(m27Var.m);
        userRouteInfo.setVolume(m27Var.p);
        userRouteInfo.setVolumeMax(m27Var.q);
        if (m27Var.e() && !o27.g()) {
            i = 0;
        } else {
            i = m27Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(m27Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        do8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        do8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final e27 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new bo8(((co8) this.H.get(p)).a);
        }
        return null;
    }

    @Override
    public final void f(k17 k17Var) {
        boolean z;
        int i = 0;
        if (k17Var != null) {
            k17Var.a();
            ArrayList c = k17Var.b.c();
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
            z = k17Var.b();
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
        co8 co8Var = new co8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        h17 h17Var = new h17(format, str3);
        u(co8Var, h17Var);
        co8Var.c = h17Var.b();
        this.H.add(co8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((co8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((co8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(m27 m27Var) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((do8) arrayList.get(i)).a == m27Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(co8 co8Var) {
        return co8Var.a.isConnecting();
    }

    public void u(co8 co8Var, h17 h17Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = co8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            h17Var.a(J);
        }
        if ((supportedTypes & 2) != 0) {
            h17Var.a(K);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = h17Var.a;
        Bundle bundle2 = h17Var.a;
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
        if (t(co8Var)) {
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

    public final void v(m27 m27Var) {
        f27 c = m27Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            do8 do8Var = new do8(m27Var, createUserRoute);
            createUserRoute.setTag(do8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(do8Var);
            this.I.add(do8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((co8) this.H.get(o)).b.equals(m27Var.b)) {
            m27Var.l();
        }
    }

    public final void w(m27 m27Var) {
        int q;
        if (m27Var.c() != this && (q = q(m27Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((do8) this.I.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(m27 m27Var) {
        if (m27Var.g()) {
            if (m27Var.c() != this) {
                int q = q(m27Var);
                if (q >= 0) {
                    z(((do8) this.I.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(m27Var.b);
            if (p >= 0) {
                z(((co8) this.H.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.H;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            i17 i17Var = ((co8) arrayList2.get(i)).c;
            if (i17Var != null) {
                if (!arrayList.contains(i17Var)) {
                    arrayList.add(i17Var);
                } else {
                    gi6.j("route descriptor already added");
                    return;
                }
            } else {
                gi6.j("route must not be null");
                return;
            }
        }
        g(new cs4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
