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
public final class v77 extends l97 {
    public final q77 H;
    public final b70 I;
    public ArrayList J;
    public final ArrayMap K;
    public final MediaRouter2 r;
    public final up4 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final u77 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public v77(Context context, up4 up4Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new u77(this);
        this.H = new q77(this);
        this.J = new ArrayList();
        this.K = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = up4Var;
        this.I = new b70(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new t77(this, (byte) 1);
        } else {
            this.x = new t77(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(k97 k97Var) {
        MediaRouter2.RoutingController routingController;
        if (!(k97Var instanceof r77) || (routingController = ((r77) k97Var).g) == null) {
            return null;
        }
        return routingController.getId();
    }

    @Override
    public final j97 c(String str) {
        for (Map.Entry entry : this.w.entrySet()) {
            r77 r77Var = (r77) entry.getValue();
            if (TextUtils.equals(str, r77Var.f)) {
                return r77Var;
            }
        }
        return null;
    }

    @Override
    public final k97 d(String str) {
        return new s77((String) this.K.get(str), null);
    }

    @Override
    public final k97 e(String str, String str2) {
        String str3 = (String) this.K.get(str);
        for (r77 r77Var : this.w.values()) {
            if (TextUtils.equals(str2, r77Var.p())) {
                return new s77(str3, r77Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new s77(str3, null);
    }

    @Override
    public final void f(q87 q87Var) {
        int i;
        boolean z;
        RouteDiscoveryPreference build;
        if (v97.c == null) {
            i = 0;
        } else {
            i = v97.c().B;
        }
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        q77 q77Var = this.H;
        u77 u77Var = this.y;
        if (i > 0) {
            x97 x97Var = v97.c().u;
            if (x97Var == null) {
                z = false;
            } else {
                z = x97Var.d;
            }
            if (q87Var == null) {
                q87Var = new q87(n97.c, false);
            }
            q87Var.a();
            ArrayList c = q87Var.b.c();
            if (z) {
                if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
                    c.add("android.media.intent.category.LIVE_AUDIO");
                }
            } else {
                c.remove("android.media.intent.category.LIVE_AUDIO");
            }
            ?? obj = new Object();
            obj.f(c);
            n97 g = obj.g();
            boolean b = q87Var.b();
            if (g != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("selector", g.a);
                bundle.putBoolean("activeScan", b);
                MediaRouter2 mediaRouter2 = this.r;
                g.a();
                if (g.b.contains(null)) {
                    si3.c();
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
                b70 b70Var = this.I;
                mediaRouter2.registerRouteCallback(b70Var, mediaRouter2$RouteCallback, build);
                this.r.registerTransferCallback(b70Var, u77Var);
                this.r.registerControllerCallback(b70Var, q77Var);
                return;
            }
            wo6.j("selector must not be null");
            return;
        }
        this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
        this.r.unregisterTransferCallback(u77Var);
        this.r.unregisterControllerCallback(q77Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str != null) {
            ArrayList arrayList = this.J;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                MediaRoute2Info e = wo6.e(obj);
                if (TextUtils.equals(e.getId(), str)) {
                    return e;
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
            MediaRoute2Info e = wo6.e(mediaRoute2Info);
            if (e != null && !arraySet.contains(e) && !e.isSystemRoute()) {
                arraySet.add(e);
                arrayList.add(e);
            }
        }
        if (arrayList.equals(this.J)) {
            return;
        }
        this.J = arrayList;
        ArrayMap arrayMap = this.K;
        arrayMap.clear();
        ArrayList arrayList2 = this.J;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            MediaRoute2Info e2 = wo6.e(obj);
            Bundle extras = e2.getExtras();
            if (extras != null && extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") != null) {
                arrayMap.put(e2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            } else {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + e2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.J;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            MediaRoute2Info e3 = wo6.e(obj2);
            o87 z = g3b.z(e3);
            if (e3 != null) {
                arrayList3.add(z);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                o87 o87Var = (o87) obj3;
                if (o87Var != null) {
                    if (!arrayList5.contains(o87Var)) {
                        arrayList5.add(o87Var);
                    } else {
                        wo6.j("route descriptor already added");
                        return;
                    }
                } else {
                    wo6.j("route must not be null");
                    return;
                }
            }
        }
        g(new dx4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        n87 n87Var;
        int i;
        r77 r77Var = (r77) this.w.get(routingController);
        if (r77Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i2 = g3b.i(selectedRoutes);
        int i3 = 0;
        o87 z = g3b.z(wo6.e(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(2131689663);
        o87 o87Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    o87Var = new o87(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (o87Var == null) {
            n87Var = new n87(routingController.getId(), string);
            Bundle bundle2 = n87Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            n87Var = new n87(o87Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = n87Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        n87Var.c.clear();
        n87Var.a(z.b());
        ArrayList arrayList = n87Var.b;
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
                    wo6.j("groupMemberId must not be empty");
                    return;
                }
            }
        }
        o87 b = n87Var.b();
        ArrayList i4 = g3b.i(routingController.getSelectableRoutes());
        ArrayList i5 = g3b.i(routingController.getDeselectableRoutes());
        dx4 dx4Var = (dx4) this.n;
        if (dx4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<o87> list = dx4Var.b;
        if (!list.isEmpty()) {
            for (o87 o87Var2 : list) {
                String d = o87Var2.d();
                if (i2.contains(d)) {
                    i = 3;
                } else {
                    i = 1;
                }
                arrayList2.add(new i97(o87Var2, i, i5.contains(d), i4.contains(d), true));
            }
        }
        r77Var.o = b;
        r77Var.l(b, arrayList2);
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
