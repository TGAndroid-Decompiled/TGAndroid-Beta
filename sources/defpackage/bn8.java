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
public class bn8 extends i17 implements v17 {
    public static final ArrayList J;
    public static final ArrayList K;
    public int E;
    public boolean F;
    public boolean G;
    public final ArrayList H;
    public final ArrayList I;
    public final e55 r;
    public final MediaRouter s;
    public final u17 w;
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

    public bn8(Context context, e55 e55Var) {
        super(context, new fj4(new ComponentName("android", bn8.class.getName()), (byte) 19));
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.r = e55Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new u17(this);
        this.x = x17.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static an8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof an8) {
            return (an8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.G;
        u17 u17Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(u17Var);
        }
        this.G = true;
        mediaRouter.addCallback(this.E, u17Var, (this.F ? 1 : 0) | 2);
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

    public void C(an8 an8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = an8Var.b;
        p17 p17Var = an8Var.a;
        userRouteInfo.setName(p17Var.d);
        userRouteInfo.setPlaybackType(p17Var.l);
        userRouteInfo.setPlaybackStream(p17Var.m);
        userRouteInfo.setVolume(p17Var.p);
        userRouteInfo.setVolumeMax(p17Var.q);
        if (p17Var.e() && !r17.g()) {
            i = 0;
        } else {
            i = p17Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(p17Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        an8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        an8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final h17 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new ym8(((zm8) this.H.get(p)).a);
        }
        return null;
    }

    @Override
    public final void f(n07 n07Var) {
        boolean z;
        int i = 0;
        if (n07Var != null) {
            n07Var.a();
            ArrayList c = n07Var.b.c();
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
            z = n07Var.b();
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
        zm8 zm8Var = new zm8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        k07 k07Var = new k07(format, str3);
        u(zm8Var, k07Var);
        zm8Var.c = k07Var.b();
        this.H.add(zm8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((zm8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((zm8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(p17 p17Var) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((an8) arrayList.get(i)).a == p17Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(zm8 zm8Var) {
        return zm8Var.a.isConnecting();
    }

    public void u(zm8 zm8Var, k07 k07Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = zm8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            k07Var.a(J);
        }
        if ((supportedTypes & 2) != 0) {
            k07Var.a(K);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = k07Var.a;
        Bundle bundle2 = k07Var.a;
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
        if (t(zm8Var)) {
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

    public final void v(p17 p17Var) {
        i17 c = p17Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            an8 an8Var = new an8(p17Var, createUserRoute);
            createUserRoute.setTag(an8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(an8Var);
            this.I.add(an8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((zm8) this.H.get(o)).b.equals(p17Var.b)) {
            p17Var.l();
        }
    }

    public final void w(p17 p17Var) {
        int q;
        if (p17Var.c() != this && (q = q(p17Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((an8) this.I.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(p17 p17Var) {
        if (p17Var.g()) {
            if (p17Var.c() != this) {
                int q = q(p17Var);
                if (q >= 0) {
                    z(((an8) this.I.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(p17Var.b);
            if (p >= 0) {
                z(((zm8) this.H.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.H;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            l07 l07Var = ((zm8) arrayList2.get(i)).c;
            if (l07Var != null) {
                if (!arrayList.contains(l07Var)) {
                    arrayList.add(l07Var);
                } else {
                    ih6.i("route descriptor already added");
                    return;
                }
            } else {
                ih6.i("route must not be null");
                return;
            }
        }
        g(new nr4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
