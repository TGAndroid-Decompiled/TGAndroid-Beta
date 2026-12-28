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
public class vn8 extends g27 implements u27 {
    public static final ArrayList M;
    public static final ArrayList N;
    public int H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    public final m75 r;
    public final MediaRouter s;
    public final t27 w;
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

    public vn8(Context context, m75 m75Var) {
        super(context, new yd3(new ComponentName("android", vn8.class.getName()), (byte) 29));
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.r = m75Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new t27(this);
        this.x = w27.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static un8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof un8) {
            return (un8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.J;
        t27 t27Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(t27Var);
        }
        this.J = true;
        mediaRouter.addCallback(this.H, t27Var, (this.I ? 1 : 0) | 2);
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

    public void C(un8 un8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = un8Var.b;
        o27 o27Var = un8Var.a;
        userRouteInfo.setName(o27Var.d);
        userRouteInfo.setPlaybackType(o27Var.l);
        userRouteInfo.setPlaybackStream(o27Var.m);
        userRouteInfo.setVolume(o27Var.p);
        userRouteInfo.setVolumeMax(o27Var.q);
        if (o27Var.e() && !q27.g()) {
            i = 0;
        } else {
            i = o27Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(o27Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        un8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        un8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final f27 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new sn8(((tn8) this.K.get(p)).a);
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
        tn8 tn8Var = new tn8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        i17 i17Var = new i17(format, str3);
        u(tn8Var, i17Var);
        tn8Var.c = i17Var.b();
        this.K.add(tn8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((tn8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((tn8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(o27 o27Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((un8) arrayList.get(i)).a == o27Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(tn8 tn8Var) {
        return tn8Var.a.isConnecting();
    }

    public void u(tn8 tn8Var, i17 i17Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = tn8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            i17Var.a(M);
        }
        if ((supportedTypes & 2) != 0) {
            i17Var.a(N);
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
        if (t(tn8Var)) {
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

    public final void v(o27 o27Var) {
        g27 c = o27Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            un8 un8Var = new un8(o27Var, createUserRoute);
            createUserRoute.setTag(un8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(un8Var);
            this.L.add(un8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((tn8) this.K.get(o)).b.equals(o27Var.b)) {
            o27Var.l();
        }
    }

    public final void w(o27 o27Var) {
        int q;
        if (o27Var.c() != this && (q = q(o27Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((un8) this.L.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(o27 o27Var) {
        if (o27Var.g()) {
            if (o27Var.c() != this) {
                int q = q(o27Var);
                if (q >= 0) {
                    z(((un8) this.L.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(o27Var.b);
            if (p >= 0) {
                z(((tn8) this.K.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.K;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            j17 j17Var = ((tn8) arrayList2.get(i)).c;
            if (j17Var != null) {
                if (!arrayList.contains(j17Var)) {
                    arrayList.add(j17Var);
                } else {
                    ji6.l("route descriptor already added");
                    return;
                }
            } else {
                ji6.l("route must not be null");
                return;
            }
        }
        g(new ys4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
