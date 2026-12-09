package defpackage;

import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class d07 extends u17 {
    public final yz6 E;
    public final p50 F;
    public ArrayList G;
    public final ArrayMap H;
    public final MediaRouter2 r;
    public final tm4 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final c07 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public d07(Context context, tm4 tm4Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new c07(this);
        this.E = new yz6(this);
        this.G = new ArrayList();
        this.H = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = tm4Var;
        this.F = new p50(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new b07(this, (byte) 1);
        } else {
            this.x = new b07(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(t17 t17Var) {
        MediaRouter2.RoutingController routingController;
        if (!(t17Var instanceof zz6) || (routingController = ((zz6) t17Var).g) == null) {
            return null;
        }
        return routingController.getId();
    }

    @Override
    public final s17 c(String str) {
        for (Map.Entry entry : this.w.entrySet()) {
            zz6 zz6Var = (zz6) entry.getValue();
            if (TextUtils.equals(str, zz6Var.f)) {
                return zz6Var;
            }
        }
        return null;
    }

    @Override
    public final t17 d(String str) {
        return new a07((String) this.H.get(str), null);
    }

    @Override
    public final t17 e(String str, String str2) {
        String str3 = (String) this.H.get(str);
        for (zz6 zz6Var : this.w.values()) {
            if (TextUtils.equals(str2, zz6Var.p())) {
                return new a07(str3, zz6Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new a07(str3, null);
    }

    @Override
    public final void f(z07 z07Var) {
        int i;
        boolean z;
        RouteDiscoveryPreference build;
        if (d27.c == null) {
            i = 0;
        } else {
            i = d27.c().B;
        }
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        yz6 yz6Var = this.E;
        c07 c07Var = this.y;
        if (i > 0) {
            f27 f27Var = d27.c().u;
            if (f27Var == null) {
                z = false;
            } else {
                z = f27Var.d;
            }
            if (z07Var == null) {
                z07Var = new z07(v17.c, false);
            }
            z07Var.a();
            ArrayList c = z07Var.b.c();
            if (z) {
                if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
                    c.add("android.media.intent.category.LIVE_AUDIO");
                }
            } else {
                c.remove("android.media.intent.category.LIVE_AUDIO");
            }
            ?? obj = new Object();
            obj.a(c);
            v17 b = obj.b();
            boolean b2 = z07Var.b();
            if (b != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("selector", b.a);
                bundle.putBoolean("activeScan", b2);
                MediaRouter2 mediaRouter2 = this.r;
                b.a();
                if (b.b.contains(null)) {
                    ef3.c();
                    build = new RouteDiscoveryPreference.Builder(new ArrayList(), false).build();
                } else {
                    boolean z2 = bundle.getBoolean("activeScan");
                    ArrayList arrayList = new ArrayList();
                    ArrayList c2 = b.c();
                    int size = c2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = c2.get(i2);
                        i2++;
                        String str = (String) obj2;
                        str.getClass();
                        char c3 = 65535;
                        switch (str.hashCode()) {
                            case -2065577523:
                                if (str.equals("android.media.intent.category.REMOTE_PLAYBACK")) {
                                    c3 = 0;
                                    break;
                                }
                                break;
                            case 956939050:
                                if (str.equals("android.media.intent.category.LIVE_AUDIO")) {
                                    c3 = 1;
                                    break;
                                }
                                break;
                            case 975975375:
                                if (str.equals("android.media.intent.category.LIVE_VIDEO")) {
                                    c3 = 2;
                                    break;
                                }
                                break;
                        }
                        switch (c3) {
                            case 0:
                                str = "android.media.route.feature.REMOTE_PLAYBACK";
                                break;
                            case 1:
                                str = "android.media.route.feature.LIVE_AUDIO";
                                break;
                            case 2:
                                str = "android.media.route.feature.LIVE_VIDEO";
                                break;
                        }
                        arrayList.add(str);
                    }
                    build = new RouteDiscoveryPreference.Builder(arrayList, z2).build();
                }
                p50 p50Var = this.F;
                mediaRouter2.registerRouteCallback(p50Var, mediaRouter2$RouteCallback, build);
                this.r.registerTransferCallback(p50Var, c07Var);
                this.r.registerControllerCallback(p50Var, yz6Var);
                return;
            }
            jh6.j("selector must not be null");
            return;
        }
        this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
        this.r.unregisterTransferCallback(c07Var);
        this.r.unregisterControllerCallback(yz6Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str != null) {
            ArrayList arrayList = this.G;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                MediaRoute2Info f = jh6.f(obj);
                if (TextUtils.equals(f.getId(), str)) {
                    return f;
                }
            }
            return null;
        }
        return null;
    }

    public final void q() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        for (MediaRoute2Info mediaRoute2Info : this.r.getRoutes()) {
            MediaRoute2Info f = jh6.f(mediaRoute2Info);
            if (f != null && !arraySet.contains(f) && !f.isSystemRoute()) {
                arraySet.add(f);
                arrayList.add(f);
            }
        }
        if (arrayList.equals(this.G)) {
            return;
        }
        this.G = arrayList;
        ArrayMap arrayMap = this.H;
        arrayMap.clear();
        ArrayList arrayList2 = this.G;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            MediaRoute2Info f2 = jh6.f(obj);
            Bundle extras = f2.getExtras();
            if (extras != null && extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") != null) {
                arrayMap.put(f2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            } else {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + f2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.G;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            MediaRoute2Info f3 = jh6.f(obj2);
            x07 z = ssa.z(f3);
            if (f3 != null) {
                arrayList3.add(z);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                x07 x07Var = (x07) obj3;
                if (x07Var != null) {
                    if (!arrayList5.contains(x07Var)) {
                        arrayList5.add(x07Var);
                    } else {
                        jh6.j("route descriptor already added");
                        return;
                    }
                } else {
                    jh6.j("route must not be null");
                    return;
                }
            }
        }
        g(new pr4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        w07 w07Var;
        int i;
        zz6 zz6Var = (zz6) this.w.get(routingController);
        if (zz6Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i2 = ssa.i(selectedRoutes);
        int i3 = 0;
        x07 z = ssa.z(jh6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(2131689663);
        x07 x07Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    x07Var = new x07(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (x07Var == null) {
            w07Var = new w07(routingController.getId(), string);
            Bundle bundle2 = w07Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            w07Var = new w07(x07Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = w07Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        w07Var.c.clear();
        w07Var.a(z.b());
        ArrayList arrayList = w07Var.b;
        arrayList.clear();
        if (!i2.isEmpty()) {
            int size = i2.size();
            while (i3 < size) {
                Object obj = i2.get(i3);
                i3++;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                } else {
                    jh6.j("groupMemberId must not be empty");
                    return;
                }
            }
        }
        x07 b = w07Var.b();
        ArrayList i4 = ssa.i(routingController.getSelectableRoutes());
        ArrayList i5 = ssa.i(routingController.getDeselectableRoutes());
        pr4 pr4Var = (pr4) this.n;
        if (pr4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<x07> list = pr4Var.b;
        if (!list.isEmpty()) {
            for (x07 x07Var2 : list) {
                String d = x07Var2.d();
                if (i2.contains(d)) {
                    i = 3;
                } else {
                    i = 1;
                }
                arrayList2.add(new r17(x07Var2, i, i5.contains(d), i4.contains(d), true));
            }
        }
        zz6Var.o = b;
        zz6Var.l(b, arrayList2);
    }

    public final void s(String str) {
        MediaRoute2Info o = o(str);
        if (o == null) {
            Log.w("MR2Provider", "transferTo: Specified route not found. routeId=" + str);
            return;
        }
        this.r.transferTo(o);
    }
}
