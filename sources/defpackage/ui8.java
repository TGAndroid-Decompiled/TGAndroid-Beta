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
public class ui8 extends hy6 implements uy6 {
    public static final ArrayList J;
    public static final ArrayList K;
    public int E;
    public boolean F;
    public boolean G;
    public final ArrayList H;
    public final ArrayList I;
    public final s15 r;
    public final MediaRouter s;
    public final ty6 w;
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

    public ui8(Context context, s15 s15Var) {
        super(context, new yj3(new ComponentName("android", ui8.class.getName()), (byte) 20));
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.r = s15Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new ty6(this);
        this.x = wy6.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static ti8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof ti8) {
            return (ti8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.G;
        ty6 ty6Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(ty6Var);
        }
        this.G = true;
        mediaRouter.addCallback(this.E, ty6Var, (this.F ? 1 : 0) | 2);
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

    public void C(ti8 ti8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = ti8Var.b;
        oy6 oy6Var = ti8Var.a;
        userRouteInfo.setName(oy6Var.d);
        userRouteInfo.setPlaybackType(oy6Var.l);
        userRouteInfo.setPlaybackStream(oy6Var.m);
        userRouteInfo.setVolume(oy6Var.p);
        userRouteInfo.setVolumeMax(oy6Var.q);
        if (oy6Var.e() && !qy6.g()) {
            i = 0;
        } else {
            i = oy6Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(oy6Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        ti8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        ti8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final gy6 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new ri8(((si8) this.H.get(p)).a);
        }
        return null;
    }

    @Override
    public final void f(mx6 mx6Var) {
        boolean z;
        int i = 0;
        if (mx6Var != null) {
            mx6Var.a();
            ArrayList c = mx6Var.b.c();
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
            z = mx6Var.b();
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
        si8 si8Var = new si8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        jx6 jx6Var = new jx6(format, str3);
        u(si8Var, jx6Var);
        si8Var.c = jx6Var.b();
        this.H.add(si8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((si8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((si8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(oy6 oy6Var) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ti8) arrayList.get(i)).a == oy6Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(si8 si8Var) {
        return si8Var.a.isConnecting();
    }

    public void u(si8 si8Var, jx6 jx6Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = si8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            jx6Var.a(J);
        }
        if ((supportedTypes & 2) != 0) {
            jx6Var.a(K);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = jx6Var.a;
        Bundle bundle2 = jx6Var.a;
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
        if (t(si8Var)) {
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

    public final void v(oy6 oy6Var) {
        hy6 c = oy6Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            ti8 ti8Var = new ti8(oy6Var, createUserRoute);
            createUserRoute.setTag(ti8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(ti8Var);
            this.I.add(ti8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((si8) this.H.get(o)).b.equals(oy6Var.b)) {
            oy6Var.l();
        }
    }

    public final void w(oy6 oy6Var) {
        int q;
        if (oy6Var.c() != this && (q = q(oy6Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((ti8) this.I.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(oy6 oy6Var) {
        if (oy6Var.g()) {
            if (oy6Var.c() != this) {
                int q = q(oy6Var);
                if (q >= 0) {
                    z(((ti8) this.I.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(oy6Var.b);
            if (p >= 0) {
                z(((si8) this.H.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.H;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            kx6 kx6Var = ((si8) arrayList2.get(i)).c;
            if (kx6Var != null) {
                if (!arrayList.contains(kx6Var)) {
                    arrayList.add(kx6Var);
                } else {
                    wd6.i("route descriptor already added");
                    return;
                }
            } else {
                wd6.i("route must not be null");
                return;
            }
        }
        g(new ip4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
