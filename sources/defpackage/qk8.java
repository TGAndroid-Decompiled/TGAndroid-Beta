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
public class qk8 extends yz6 implements m07 {
    public static final ArrayList J;
    public static final ArrayList K;
    public int E;
    public boolean F;
    public boolean G;
    public final ArrayList H;
    public final ArrayList I;
    public final k35 r;
    public final MediaRouter s;
    public final l07 w;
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

    public qk8(Context context, k35 k35Var) {
        super(context, new gj4(new ComponentName("android", qk8.class.getName()), (byte) 17));
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.r = k35Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new l07(this);
        this.x = o07.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static pk8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof pk8) {
            return (pk8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.G;
        l07 l07Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(l07Var);
        }
        this.G = true;
        mediaRouter.addCallback(this.E, l07Var, (this.F ? 1 : 0) | 2);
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

    public void C(pk8 pk8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = pk8Var.b;
        g07 g07Var = pk8Var.a;
        userRouteInfo.setName(g07Var.d);
        userRouteInfo.setPlaybackType(g07Var.l);
        userRouteInfo.setPlaybackStream(g07Var.m);
        userRouteInfo.setVolume(g07Var.p);
        userRouteInfo.setVolumeMax(g07Var.q);
        if (g07Var.e() && !i07.g()) {
            i = 0;
        } else {
            i = g07Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(g07Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        pk8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        pk8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final xz6 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new nk8(((ok8) this.H.get(p)).a);
        }
        return null;
    }

    @Override
    public final void f(dz6 dz6Var) {
        boolean z;
        int i = 0;
        if (dz6Var != null) {
            dz6Var.a();
            ArrayList c = dz6Var.b.c();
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
            z = dz6Var.b();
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
        ok8 ok8Var = new ok8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        az6 az6Var = new az6(format, str3);
        u(ok8Var, az6Var);
        ok8Var.c = az6Var.b();
        this.H.add(ok8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ok8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ok8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(g07 g07Var) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((pk8) arrayList.get(i)).a == g07Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(ok8 ok8Var) {
        return ok8Var.a.isConnecting();
    }

    public void u(ok8 ok8Var, az6 az6Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = ok8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            az6Var.a(J);
        }
        if ((supportedTypes & 2) != 0) {
            az6Var.a(K);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = az6Var.a;
        Bundle bundle2 = az6Var.a;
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
        if (t(ok8Var)) {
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

    public final void v(g07 g07Var) {
        yz6 c = g07Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            pk8 pk8Var = new pk8(g07Var, createUserRoute);
            createUserRoute.setTag(pk8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(pk8Var);
            this.I.add(pk8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((ok8) this.H.get(o)).b.equals(g07Var.b)) {
            g07Var.l();
        }
    }

    public final void w(g07 g07Var) {
        int q;
        if (g07Var.c() != this && (q = q(g07Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((pk8) this.I.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(g07 g07Var) {
        if (g07Var.g()) {
            if (g07Var.c() != this) {
                int q = q(g07Var);
                if (q >= 0) {
                    z(((pk8) this.I.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(g07Var.b);
            if (p >= 0) {
                z(((ok8) this.H.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.H;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            bz6 bz6Var = ((ok8) arrayList2.get(i)).c;
            if (bz6Var != null) {
                if (!arrayList.contains(bz6Var)) {
                    arrayList.add(bz6Var);
                } else {
                    of6.i("route descriptor already added");
                    return;
                }
            } else {
                of6.i("route must not be null");
                return;
            }
        }
        g(new yq4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
