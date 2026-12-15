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
public final class s07 extends i27 {
    public final n07 E;
    public final q50 F;
    public ArrayList G;
    public final ArrayMap H;
    public final MediaRouter2 r;
    public final pd3 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final r07 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public s07(Context context, pd3 pd3Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new r07(this);
        this.E = new n07(this);
        this.G = new ArrayList();
        this.H = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = pd3Var;
        this.F = new q50(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new q07(this, (byte) 1);
        } else {
            this.x = new q07(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(h27 h27Var) {
        MediaRouter2.RoutingController routingController;
        if (!(h27Var instanceof o07) || (routingController = ((o07) h27Var).g) == null) {
            return null;
        }
        return routingController.getId();
    }

    @Override
    public final g27 c(String str) {
        for (Map.Entry entry : this.w.entrySet()) {
            o07 o07Var = (o07) entry.getValue();
            if (TextUtils.equals(str, o07Var.f)) {
                return o07Var;
            }
        }
        return null;
    }

    @Override
    public final h27 d(String str) {
        return new p07((String) this.H.get(str), null);
    }

    @Override
    public final h27 e(String str, String str2) {
        String str3 = (String) this.H.get(str);
        for (o07 o07Var : this.w.values()) {
            if (TextUtils.equals(str2, o07Var.p())) {
                return new p07(str3, o07Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new p07(str3, null);
    }

    @Override
    public final void f(n17 n17Var) {
        int i;
        boolean z;
        RouteDiscoveryPreference build;
        if (r27.c == null) {
            i = 0;
        } else {
            i = r27.c().B;
        }
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        n07 n07Var = this.E;
        r07 r07Var = this.y;
        if (i > 0) {
            t27 t27Var = r27.c().u;
            if (t27Var == null) {
                z = false;
            } else {
                z = t27Var.d;
            }
            if (n17Var == null) {
                n17Var = new n17(j27.c, false);
            }
            n17Var.a();
            ArrayList c = n17Var.b.c();
            if (z) {
                if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
                    c.add("android.media.intent.category.LIVE_AUDIO");
                }
            } else {
                c.remove("android.media.intent.category.LIVE_AUDIO");
            }
            ?? obj = new Object();
            obj.a(c);
            j27 b = obj.b();
            boolean b2 = n17Var.b();
            if (b != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("selector", b.a);
                bundle.putBoolean("activeScan", b2);
                MediaRouter2 mediaRouter2 = this.r;
                b.a();
                if (b.b.contains(null)) {
                    pf3.c();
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
                q50 q50Var = this.F;
                mediaRouter2.registerRouteCallback(q50Var, mediaRouter2$RouteCallback, build);
                this.r.registerTransferCallback(q50Var, r07Var);
                this.r.registerControllerCallback(q50Var, n07Var);
                return;
            }
            ji6.j("selector must not be null");
            return;
        }
        this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
        this.r.unregisterTransferCallback(r07Var);
        this.r.unregisterControllerCallback(n07Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str != null) {
            ArrayList arrayList = this.G;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                MediaRoute2Info g = ji6.g(obj);
                if (TextUtils.equals(g.getId(), str)) {
                    return g;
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
            MediaRoute2Info g = ji6.g(mediaRoute2Info);
            if (g != null && !arraySet.contains(g) && !g.isSystemRoute()) {
                arraySet.add(g);
                arrayList.add(g);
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
            MediaRoute2Info g2 = ji6.g(obj);
            Bundle extras = g2.getExtras();
            if (extras != null && extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") != null) {
                arrayMap.put(g2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            } else {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + g2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.G;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            MediaRoute2Info g3 = ji6.g(obj2);
            l17 z = zta.z(g3);
            if (g3 != null) {
                arrayList3.add(z);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                l17 l17Var = (l17) obj3;
                if (l17Var != null) {
                    if (!arrayList5.contains(l17Var)) {
                        arrayList5.add(l17Var);
                    } else {
                        ji6.j("route descriptor already added");
                        return;
                    }
                } else {
                    ji6.j("route must not be null");
                    return;
                }
            }
        }
        g(new ds4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        k17 k17Var;
        int i;
        o07 o07Var = (o07) this.w.get(routingController);
        if (o07Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i2 = zta.i(selectedRoutes);
        int i3 = 0;
        l17 z = zta.z(ji6.g(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(2131689663);
        l17 l17Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    l17Var = new l17(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (l17Var == null) {
            k17Var = new k17(routingController.getId(), string);
            Bundle bundle2 = k17Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            k17Var = new k17(l17Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = k17Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        k17Var.c.clear();
        k17Var.a(z.b());
        ArrayList arrayList = k17Var.b;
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
                    ji6.j("groupMemberId must not be empty");
                    return;
                }
            }
        }
        l17 b = k17Var.b();
        ArrayList i4 = zta.i(routingController.getSelectableRoutes());
        ArrayList i5 = zta.i(routingController.getDeselectableRoutes());
        ds4 ds4Var = (ds4) this.n;
        if (ds4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<l17> list = ds4Var.b;
        if (!list.isEmpty()) {
            for (l17 l17Var2 : list) {
                String d = l17Var2.d();
                if (i2.contains(d)) {
                    i = 3;
                } else {
                    i = 1;
                }
                arrayList2.add(new f27(l17Var2, i, i5.contains(d), i4.contains(d), true));
            }
        }
        o07Var.o = b;
        o07Var.l(b, arrayList2);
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
