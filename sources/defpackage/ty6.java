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
public final class ty6 extends j07 {
    public final oy6 E;
    public final f50 F;
    public ArrayList G;
    public final ArrayMap H;
    public final MediaRouter2 r;
    public final or3 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final sy6 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public ty6(Context context, or3 or3Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new sy6(this);
        this.E = new oy6(this);
        this.G = new ArrayList();
        this.H = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = or3Var;
        this.F = new f50(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new ry6(this, (byte) 1);
        } else {
            this.x = new ry6(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(i07 i07Var) {
        MediaRouter2.RoutingController routingController;
        if (!(i07Var instanceof py6) || (routingController = ((py6) i07Var).g) == null) {
            return null;
        }
        return routingController.getId();
    }

    @Override
    public final h07 c(String str) {
        for (Map.Entry entry : this.w.entrySet()) {
            py6 py6Var = (py6) entry.getValue();
            if (TextUtils.equals(str, py6Var.f)) {
                return py6Var;
            }
        }
        return null;
    }

    @Override
    public final i07 d(String str) {
        return new qy6((String) this.H.get(str), null);
    }

    @Override
    public final i07 e(String str, String str2) {
        String str3 = (String) this.H.get(str);
        for (py6 py6Var : this.w.values()) {
            if (TextUtils.equals(str2, py6Var.p())) {
                return new qy6(str3, py6Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new qy6(str3, null);
    }

    @Override
    public final void f(oz6 oz6Var) {
        int i;
        boolean z;
        RouteDiscoveryPreference build;
        if (t07.c == null) {
            i = 0;
        } else {
            i = t07.c().B;
        }
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        oy6 oy6Var = this.E;
        sy6 sy6Var = this.y;
        if (i > 0) {
            v07 v07Var = t07.c().u;
            if (v07Var == null) {
                z = false;
            } else {
                z = v07Var.d;
            }
            if (oz6Var == null) {
                oz6Var = new oz6(l07.c, false);
            }
            oz6Var.a();
            ArrayList c = oz6Var.b.c();
            if (z) {
                if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
                    c.add("android.media.intent.category.LIVE_AUDIO");
                }
            } else {
                c.remove("android.media.intent.category.LIVE_AUDIO");
            }
            ?? obj = new Object();
            obj.f(c);
            l07 g = obj.g();
            boolean b = oz6Var.b();
            if (g != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("selector", g.a);
                bundle.putBoolean("activeScan", b);
                MediaRouter2 mediaRouter2 = this.r;
                g.a();
                if (g.b.contains(null)) {
                    te3.c();
                    build = new RouteDiscoveryPreference.Builder(new ArrayList(), false).build();
                } else {
                    boolean z2 = bundle.getBoolean("activeScan");
                    ArrayList arrayList = new ArrayList();
                    ArrayList c2 = g.c();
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
                f50 f50Var = this.F;
                mediaRouter2.registerRouteCallback(f50Var, mediaRouter2$RouteCallback, build);
                this.r.registerTransferCallback(f50Var, sy6Var);
                this.r.registerControllerCallback(f50Var, oy6Var);
                return;
            }
            zf6.i("selector must not be null");
            return;
        }
        this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
        this.r.unregisterTransferCallback(sy6Var);
        this.r.unregisterControllerCallback(oy6Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str != null) {
            ArrayList arrayList = this.G;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                MediaRoute2Info f = zf6.f(obj);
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
            MediaRoute2Info f = zf6.f(mediaRoute2Info);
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
            MediaRoute2Info f2 = zf6.f(obj);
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
            MediaRoute2Info f3 = zf6.f(obj2);
            mz6 x = jra.x(f3);
            if (f3 != null) {
                arrayList3.add(x);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                mz6 mz6Var = (mz6) obj3;
                if (mz6Var != null) {
                    if (!arrayList5.contains(mz6Var)) {
                        arrayList5.add(mz6Var);
                    } else {
                        zf6.i("route descriptor already added");
                        return;
                    }
                } else {
                    zf6.i("route must not be null");
                    return;
                }
            }
        }
        g(new hr4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        lz6 lz6Var;
        int i;
        py6 py6Var = (py6) this.w.get(routingController);
        if (py6Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList h = jra.h(selectedRoutes);
        int i2 = 0;
        mz6 x = jra.x(zf6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(2131689663);
        mz6 mz6Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    mz6Var = new mz6(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (mz6Var == null) {
            lz6Var = new lz6(routingController.getId(), string);
            Bundle bundle2 = lz6Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            lz6Var = new lz6(mz6Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = lz6Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        lz6Var.c.clear();
        lz6Var.a(x.b());
        ArrayList arrayList = lz6Var.b;
        arrayList.clear();
        if (!h.isEmpty()) {
            int size = h.size();
            while (i2 < size) {
                Object obj = h.get(i2);
                i2++;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                } else {
                    zf6.i("groupMemberId must not be empty");
                    return;
                }
            }
        }
        mz6 b = lz6Var.b();
        ArrayList h2 = jra.h(routingController.getSelectableRoutes());
        ArrayList h3 = jra.h(routingController.getDeselectableRoutes());
        hr4 hr4Var = (hr4) this.n;
        if (hr4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<mz6> list = hr4Var.b;
        if (!list.isEmpty()) {
            for (mz6 mz6Var2 : list) {
                String d = mz6Var2.d();
                if (h.contains(d)) {
                    i = 3;
                } else {
                    i = 1;
                }
                arrayList2.add(new g07(mz6Var2, i, h3.contains(d), h2.contains(d), true));
            }
        }
        py6Var.o = b;
        py6Var.l(b, arrayList2);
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
