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
public final class u17 extends l37 {
    public final p17 E;
    public final q50 F;
    public ArrayList G;
    public final ArrayMap H;
    public final MediaRouter2 r;
    public final en4 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final t17 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public u17(Context context, en4 en4Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new t17(this);
        this.E = new p17(this);
        this.G = new ArrayList();
        this.H = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = en4Var;
        this.F = new q50(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new s17(this, (byte) 1);
        } else {
            this.x = new s17(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(k37 k37Var) {
        MediaRouter2.RoutingController routingController;
        if (!(k37Var instanceof q17) || (routingController = ((q17) k37Var).g) == null) {
            return null;
        }
        return routingController.getId();
    }

    @Override
    public final j37 c(String str) {
        for (Map.Entry entry : this.w.entrySet()) {
            q17 q17Var = (q17) entry.getValue();
            if (TextUtils.equals(str, q17Var.f)) {
                return q17Var;
            }
        }
        return null;
    }

    @Override
    public final k37 d(String str) {
        return new r17((String) this.H.get(str), null);
    }

    @Override
    public final k37 e(String str, String str2) {
        String str3 = (String) this.H.get(str);
        for (q17 q17Var : this.w.values()) {
            if (TextUtils.equals(str2, q17Var.p())) {
                return new r17(str3, q17Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new r17(str3, null);
    }

    @Override
    public final void f(q27 q27Var) {
        int i;
        boolean z;
        RouteDiscoveryPreference build;
        if (u37.c == null) {
            i = 0;
        } else {
            i = u37.c().B;
        }
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        p17 p17Var = this.E;
        t17 t17Var = this.y;
        if (i > 0) {
            w37 w37Var = u37.c().u;
            if (w37Var == null) {
                z = false;
            } else {
                z = w37Var.d;
            }
            if (q27Var == null) {
                q27Var = new q27(m37.c, false);
            }
            q27Var.a();
            ArrayList c = q27Var.b.c();
            if (z) {
                if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
                    c.add("android.media.intent.category.LIVE_AUDIO");
                }
            } else {
                c.remove("android.media.intent.category.LIVE_AUDIO");
            }
            ?? obj = new Object();
            obj.a(c);
            m37 b = obj.b();
            boolean b2 = q27Var.b();
            if (b != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("selector", b.a);
                bundle.putBoolean("activeScan", b2);
                MediaRouter2 mediaRouter2 = this.r;
                b.a();
                if (b.b.contains(null)) {
                    mf3.c();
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
                this.r.registerTransferCallback(q50Var, t17Var);
                this.r.registerControllerCallback(q50Var, p17Var);
                return;
            }
            vi6.i("selector must not be null");
            return;
        }
        this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
        this.r.unregisterTransferCallback(t17Var);
        this.r.unregisterControllerCallback(p17Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str != null) {
            ArrayList arrayList = this.G;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                MediaRoute2Info f = vi6.f(obj);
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
            MediaRoute2Info f = vi6.f(mediaRoute2Info);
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
            MediaRoute2Info f2 = vi6.f(obj);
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
            MediaRoute2Info f3 = vi6.f(obj2);
            o27 z = qva.z(f3);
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
                o27 o27Var = (o27) obj3;
                if (o27Var != null) {
                    if (!arrayList5.contains(o27Var)) {
                        arrayList5.add(o27Var);
                    } else {
                        vi6.i("route descriptor already added");
                        return;
                    }
                } else {
                    vi6.i("route must not be null");
                    return;
                }
            }
        }
        g(new ds4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        n27 n27Var;
        int i;
        q17 q17Var = (q17) this.w.get(routingController);
        if (q17Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i2 = qva.i(selectedRoutes);
        int i3 = 0;
        o27 z = qva.z(vi6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(2131689663);
        o27 o27Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    o27Var = new o27(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (o27Var == null) {
            n27Var = new n27(routingController.getId(), string);
            Bundle bundle2 = n27Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            n27Var = new n27(o27Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = n27Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        n27Var.c.clear();
        n27Var.a(z.b());
        ArrayList arrayList = n27Var.b;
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
                    vi6.i("groupMemberId must not be empty");
                    return;
                }
            }
        }
        o27 b = n27Var.b();
        ArrayList i4 = qva.i(routingController.getSelectableRoutes());
        ArrayList i5 = qva.i(routingController.getDeselectableRoutes());
        ds4 ds4Var = (ds4) this.n;
        if (ds4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<o27> list = ds4Var.b;
        if (!list.isEmpty()) {
            for (o27 o27Var2 : list) {
                String d = o27Var2.d();
                if (i2.contains(d)) {
                    i = 3;
                } else {
                    i = 1;
                }
                arrayList2.add(new i37(o27Var2, i, i5.contains(d), i4.contains(d), true));
            }
        }
        q17Var.o = b;
        q17Var.l(b, arrayList2);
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
