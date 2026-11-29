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
public class vh8 extends zx6 implements my6 {
    public static final ArrayList J;
    public static final ArrayList K;
    public int E;
    public boolean F;
    public boolean G;
    public final ArrayList H;
    public final ArrayList I;
    public final t15 r;
    public final MediaRouter s;
    public final ly6 w;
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

    public vh8(Context context, t15 t15Var) {
        super(context, new tk3(new ComponentName("android", vh8.class.getName()), (byte) 20));
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.r = t15Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new ly6(this);
        this.x = oy6.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static uh8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof uh8) {
            return (uh8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.G;
        ly6 ly6Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(ly6Var);
        }
        this.G = true;
        mediaRouter.addCallback(this.E, ly6Var, (this.F ? 1 : 0) | 2);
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

    public void C(uh8 uh8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = uh8Var.b;
        gy6 gy6Var = uh8Var.a;
        userRouteInfo.setName(gy6Var.d);
        userRouteInfo.setPlaybackType(gy6Var.l);
        userRouteInfo.setPlaybackStream(gy6Var.m);
        userRouteInfo.setVolume(gy6Var.p);
        userRouteInfo.setVolumeMax(gy6Var.q);
        if (gy6Var.e() && !iy6.g()) {
            i = 0;
        } else {
            i = gy6Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(gy6Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        uh8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        uh8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final yx6 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new sh8(((th8) this.H.get(p)).a);
        }
        return null;
    }

    @Override
    public final void f(ex6 ex6Var) {
        boolean z;
        int i = 0;
        if (ex6Var != null) {
            ex6Var.a();
            ArrayList c = ex6Var.b.c();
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
            z = ex6Var.b();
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
        th8 th8Var = new th8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        bx6 bx6Var = new bx6(format, str3);
        u(th8Var, bx6Var);
        th8Var.c = bx6Var.b();
        this.H.add(th8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((th8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((th8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(gy6 gy6Var) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((uh8) arrayList.get(i)).a == gy6Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(th8 th8Var) {
        return th8Var.a.isConnecting();
    }

    public void u(th8 th8Var, bx6 bx6Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = th8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            bx6Var.a(J);
        }
        if ((supportedTypes & 2) != 0) {
            bx6Var.a(K);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = bx6Var.a;
        Bundle bundle2 = bx6Var.a;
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
        if (t(th8Var)) {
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

    public final void v(gy6 gy6Var) {
        zx6 c = gy6Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            uh8 uh8Var = new uh8(gy6Var, createUserRoute);
            createUserRoute.setTag(uh8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(uh8Var);
            this.I.add(uh8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((th8) this.H.get(o)).b.equals(gy6Var.b)) {
            gy6Var.l();
        }
    }

    public final void w(gy6 gy6Var) {
        int q;
        if (gy6Var.c() != this && (q = q(gy6Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((uh8) this.I.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(gy6 gy6Var) {
        if (gy6Var.g()) {
            if (gy6Var.c() != this) {
                int q = q(gy6Var);
                if (q >= 0) {
                    z(((uh8) this.I.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(gy6Var.b);
            if (p >= 0) {
                z(((th8) this.H.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.H;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            cx6 cx6Var = ((th8) arrayList2.get(i)).c;
            if (cx6Var != null) {
                if (!arrayList.contains(cx6Var)) {
                    arrayList.add(cx6Var);
                } else {
                    no5.i("route descriptor already added");
                    return;
                }
            } else {
                no5.i("route must not be null");
                return;
            }
        }
        g(new ip4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
