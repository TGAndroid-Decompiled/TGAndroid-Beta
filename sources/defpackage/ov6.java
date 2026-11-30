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
public final class ov6 extends fx6 {
    public final jv6 E;
    public final h40 F;
    public ArrayList G;
    public final ArrayMap H;
    public final MediaRouter2 r;
    public final hk4 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final nv6 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public ov6(Context context, hk4 hk4Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new nv6(this);
        this.E = new jv6(this);
        this.G = new ArrayList();
        this.H = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = hk4Var;
        this.F = new h40(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new mv6(this, (byte) 1);
        } else {
            this.x = new mv6(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(ex6 ex6Var) {
        MediaRouter2.RoutingController routingController;
        if (!(ex6Var instanceof kv6) || (routingController = ((kv6) ex6Var).g) == null) {
            return null;
        }
        return routingController.getId();
    }

    @Override
    public final dx6 c(String str) {
        for (Map.Entry entry : this.w.entrySet()) {
            kv6 kv6Var = (kv6) entry.getValue();
            if (TextUtils.equals(str, kv6Var.f)) {
                return kv6Var;
            }
        }
        return null;
    }

    @Override
    public final ex6 d(String str) {
        return new lv6((String) this.H.get(str), null);
    }

    @Override
    public final ex6 e(String str, String str2) {
        String str3 = (String) this.H.get(str);
        for (kv6 kv6Var : this.w.values()) {
            if (TextUtils.equals(str2, kv6Var.p())) {
                return new lv6(str3, kv6Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new lv6(str3, null);
    }

    @Override
    public final void f(kw6 kw6Var) {
        int i;
        boolean z;
        RouteDiscoveryPreference build;
        if (px6.c == null) {
            i = 0;
        } else {
            i = px6.c().B;
        }
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        jv6 jv6Var = this.E;
        nv6 nv6Var = this.y;
        if (i > 0) {
            rx6 rx6Var = px6.c().u;
            if (rx6Var == null) {
                z = false;
            } else {
                z = rx6Var.d;
            }
            if (kw6Var == null) {
                kw6Var = new kw6(hx6.c, false);
            }
            kw6Var.a();
            ArrayList c = kw6Var.b.c();
            if (z) {
                if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
                    c.add("android.media.intent.category.LIVE_AUDIO");
                }
            } else {
                c.remove("android.media.intent.category.LIVE_AUDIO");
            }
            ?? obj = new Object();
            obj.a(c);
            hx6 b = obj.b();
            boolean b2 = kw6Var.b();
            if (b != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("selector", b.a);
                bundle.putBoolean("activeScan", b2);
                MediaRouter2 mediaRouter2 = this.r;
                b.a();
                if (b.b.contains(null)) {
                    dd3.c();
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
                h40 h40Var = this.F;
                mediaRouter2.registerRouteCallback(h40Var, mediaRouter2$RouteCallback, build);
                this.r.registerTransferCallback(h40Var, nv6Var);
                this.r.registerControllerCallback(h40Var, jv6Var);
                return;
            }
            kr5.i("selector must not be null");
            return;
        }
        this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
        this.r.unregisterTransferCallback(nv6Var);
        this.r.unregisterControllerCallback(jv6Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str != null) {
            ArrayList arrayList = this.G;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                MediaRoute2Info c = wr6.c(obj);
                if (TextUtils.equals(c.getId(), str)) {
                    return c;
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
            MediaRoute2Info c = wr6.c(mediaRoute2Info);
            if (c != null && !arraySet.contains(c) && !c.isSystemRoute()) {
                arraySet.add(c);
                arrayList.add(c);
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
            MediaRoute2Info c2 = wr6.c(obj);
            Bundle extras = c2.getExtras();
            if (extras != null && extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") != null) {
                arrayMap.put(c2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            } else {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + c2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.G;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            MediaRoute2Info c3 = wr6.c(obj2);
            iw6 x = yma.x(c3);
            if (c3 != null) {
                arrayList3.add(x);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                iw6 iw6Var = (iw6) obj3;
                if (iw6Var != null) {
                    if (!arrayList5.contains(iw6Var)) {
                        arrayList5.add(iw6Var);
                    } else {
                        kr5.i("route descriptor already added");
                        return;
                    }
                } else {
                    kr5.i("route must not be null");
                    return;
                }
            }
        }
        g(new dp4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        hw6 hw6Var;
        int i;
        kv6 kv6Var = (kv6) this.w.get(routingController);
        if (kv6Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList h = yma.h(selectedRoutes);
        int i2 = 0;
        iw6 x = yma.x(wr6.c(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(2131689663);
        iw6 iw6Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    iw6Var = new iw6(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (iw6Var == null) {
            hw6Var = new hw6(routingController.getId(), string);
            Bundle bundle2 = hw6Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            hw6Var = new hw6(iw6Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = hw6Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        hw6Var.c.clear();
        hw6Var.a(x.b());
        ArrayList arrayList = hw6Var.b;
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
                    kr5.i("groupMemberId must not be empty");
                    return;
                }
            }
        }
        iw6 b = hw6Var.b();
        ArrayList h2 = yma.h(routingController.getSelectableRoutes());
        ArrayList h3 = yma.h(routingController.getDeselectableRoutes());
        dp4 dp4Var = (dp4) this.n;
        if (dp4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<iw6> list = dp4Var.b;
        if (!list.isEmpty()) {
            for (iw6 iw6Var2 : list) {
                String d = iw6Var2.d();
                if (h.contains(d)) {
                    i = 3;
                } else {
                    i = 1;
                }
                arrayList2.add(new cx6(iw6Var2, i, h3.contains(d), h2.contains(d), true));
            }
        }
        kv6Var.o = b;
        kv6Var.l(b, arrayList2);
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
