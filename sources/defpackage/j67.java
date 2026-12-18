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
public final class j67 extends a87 {
    public final e67 H;
    public final b60 I;
    public ArrayList J;
    public final ArrayMap K;
    public final MediaRouter2 r;
    public final br4 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final i67 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public j67(Context context, br4 br4Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new i67(this);
        this.H = new e67(this);
        this.J = new ArrayList();
        this.K = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = br4Var;
        this.I = new b60(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new h67(this, (byte) 1);
        } else {
            this.x = new h67(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(z77 z77Var) {
        MediaRouter2.RoutingController routingController;
        if (!(z77Var instanceof f67) || (routingController = ((f67) z77Var).g) == null) {
            return null;
        }
        return routingController.getId();
    }

    @Override
    public final y77 c(String str) {
        for (Map.Entry entry : this.w.entrySet()) {
            f67 f67Var = (f67) entry.getValue();
            if (TextUtils.equals(str, f67Var.f)) {
                return f67Var;
            }
        }
        return null;
    }

    @Override
    public final z77 d(String str) {
        return new g67((String) this.K.get(str), null);
    }

    @Override
    public final z77 e(String str, String str2) {
        String str3 = (String) this.K.get(str);
        for (f67 f67Var : this.w.values()) {
            if (TextUtils.equals(str2, f67Var.p())) {
                return new g67(str3, f67Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new g67(str3, null);
    }

    @Override
    public final void f(f77 f77Var) {
        int i;
        boolean z;
        RouteDiscoveryPreference build;
        if (j87.c == null) {
            i = 0;
        } else {
            i = j87.c().B;
        }
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        e67 e67Var = this.H;
        i67 i67Var = this.y;
        if (i > 0) {
            l87 l87Var = j87.c().u;
            if (l87Var == null) {
                z = false;
            } else {
                z = l87Var.d;
            }
            if (f77Var == null) {
                f77Var = new f77(b87.c, false);
            }
            f77Var.a();
            ArrayList c = f77Var.b.c();
            if (z) {
                if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
                    c.add("android.media.intent.category.LIVE_AUDIO");
                }
            } else {
                c.remove("android.media.intent.category.LIVE_AUDIO");
            }
            ?? obj = new Object();
            obj.k(c);
            b87 m = obj.m();
            boolean b = f77Var.b();
            if (m != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("selector", m.a);
                bundle.putBoolean("activeScan", b);
                MediaRouter2 mediaRouter2 = this.r;
                m.a();
                if (m.b.contains(null)) {
                    nh3.c();
                    build = new RouteDiscoveryPreference.Builder(new ArrayList(), false).build();
                } else {
                    boolean z2 = bundle.getBoolean("activeScan");
                    ArrayList arrayList = new ArrayList();
                    ArrayList c2 = m.c();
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
                b60 b60Var = this.I;
                mediaRouter2.registerRouteCallback(b60Var, mediaRouter2$RouteCallback, build);
                this.r.registerTransferCallback(b60Var, i67Var);
                this.r.registerControllerCallback(b60Var, e67Var);
                return;
            }
            nn6.k("selector must not be null");
            return;
        }
        this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
        this.r.unregisterTransferCallback(i67Var);
        this.r.unregisterControllerCallback(e67Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str != null) {
            ArrayList arrayList = this.J;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                MediaRoute2Info e = nn6.e(obj);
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
            MediaRoute2Info e = nn6.e(mediaRoute2Info);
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
            MediaRoute2Info e2 = nn6.e(obj);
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
            MediaRoute2Info e3 = nn6.e(obj2);
            d77 z = s1b.z(e3);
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
                d77 d77Var = (d77) obj3;
                if (d77Var != null) {
                    if (!arrayList5.contains(d77Var)) {
                        arrayList5.add(d77Var);
                    } else {
                        nn6.k("route descriptor already added");
                        return;
                    }
                } else {
                    nn6.k("route must not be null");
                    return;
                }
            }
        }
        g(new zv4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        c77 c77Var;
        int i;
        f67 f67Var = (f67) this.w.get(routingController);
        if (f67Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i2 = s1b.i(selectedRoutes);
        int i3 = 0;
        d77 z = s1b.z(nn6.e(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(2131689663);
        d77 d77Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    d77Var = new d77(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (d77Var == null) {
            c77Var = new c77(routingController.getId(), string);
            Bundle bundle2 = c77Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            c77Var = new c77(d77Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = c77Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        c77Var.c.clear();
        c77Var.a(z.b());
        ArrayList arrayList = c77Var.b;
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
                    nn6.k("groupMemberId must not be empty");
                    return;
                }
            }
        }
        d77 b = c77Var.b();
        ArrayList i4 = s1b.i(routingController.getSelectableRoutes());
        ArrayList i5 = s1b.i(routingController.getDeselectableRoutes());
        zv4 zv4Var = (zv4) this.n;
        if (zv4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<d77> list = zv4Var.b;
        if (!list.isEmpty()) {
            for (d77 d77Var2 : list) {
                String d = d77Var2.d();
                if (i2.contains(d)) {
                    i = 3;
                } else {
                    i = 1;
                }
                arrayList2.add(new x77(d77Var2, i, i5.contains(d), i4.contains(d), true));
            }
        }
        f67Var.o = b;
        f67Var.l(b, arrayList2);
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
