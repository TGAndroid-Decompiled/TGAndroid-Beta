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
public final class r07 extends g27 {
    public final m07 H;
    public final k60 I;
    public ArrayList J;
    public final ArrayMap K;
    public final MediaRouter2 r;
    public final ae3 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final q07 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public r07(Context context, ae3 ae3Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new q07(this);
        this.H = new m07(this);
        this.J = new ArrayList();
        this.K = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = ae3Var;
        this.I = new k60(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new p07(this, (byte) 1);
        } else {
            this.x = new p07(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(f27 f27Var) {
        MediaRouter2.RoutingController routingController;
        if (!(f27Var instanceof n07) || (routingController = ((n07) f27Var).g) == null) {
            return null;
        }
        return routingController.getId();
    }

    @Override
    public final e27 c(String str) {
        for (Map.Entry entry : this.w.entrySet()) {
            n07 n07Var = (n07) entry.getValue();
            if (TextUtils.equals(str, n07Var.f)) {
                return n07Var;
            }
        }
        return null;
    }

    @Override
    public final f27 d(String str) {
        return new o07((String) this.K.get(str), null);
    }

    @Override
    public final f27 e(String str, String str2) {
        String str3 = (String) this.K.get(str);
        for (n07 n07Var : this.w.values()) {
            if (TextUtils.equals(str2, n07Var.p())) {
                return new o07(str3, n07Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new o07(str3, null);
    }

    @Override
    public final void f(l17 l17Var) {
        int i;
        boolean z;
        RouteDiscoveryPreference build;
        if (q27.c == null) {
            i = 0;
        } else {
            i = q27.c().B;
        }
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        m07 m07Var = this.H;
        q07 q07Var = this.y;
        if (i > 0) {
            s27 s27Var = q27.c().u;
            if (s27Var == null) {
                z = false;
            } else {
                z = s27Var.d;
            }
            if (l17Var == null) {
                l17Var = new l17(i27.c, false);
            }
            l17Var.a();
            ArrayList c = l17Var.b.c();
            if (z) {
                if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
                    c.add("android.media.intent.category.LIVE_AUDIO");
                }
            } else {
                c.remove("android.media.intent.category.LIVE_AUDIO");
            }
            ?? obj = new Object();
            obj.a(c);
            i27 b = obj.b();
            boolean b2 = l17Var.b();
            if (b != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("selector", b.a);
                bundle.putBoolean("activeScan", b2);
                MediaRouter2 mediaRouter2 = this.r;
                b.a();
                if (b.b.contains(null)) {
                    of3.c();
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
                k60 k60Var = this.I;
                mediaRouter2.registerRouteCallback(k60Var, mediaRouter2$RouteCallback, build);
                this.r.registerTransferCallback(k60Var, q07Var);
                this.r.registerControllerCallback(k60Var, m07Var);
                return;
            }
            ji6.l("selector must not be null");
            return;
        }
        this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
        this.r.unregisterTransferCallback(q07Var);
        this.r.unregisterControllerCallback(m07Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str != null) {
            ArrayList arrayList = this.J;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                MediaRoute2Info f = ji6.f(obj);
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
            MediaRoute2Info f = ji6.f(mediaRoute2Info);
            if (f != null && !arraySet.contains(f) && !f.isSystemRoute()) {
                arraySet.add(f);
                arrayList.add(f);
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
            MediaRoute2Info f2 = ji6.f(obj);
            Bundle extras = f2.getExtras();
            if (extras != null && extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") != null) {
                arrayMap.put(f2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            } else {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + f2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.J;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            MediaRoute2Info f3 = ji6.f(obj2);
            j17 z = asa.z(f3);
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
                j17 j17Var = (j17) obj3;
                if (j17Var != null) {
                    if (!arrayList5.contains(j17Var)) {
                        arrayList5.add(j17Var);
                    } else {
                        ji6.l("route descriptor already added");
                        return;
                    }
                } else {
                    ji6.l("route must not be null");
                    return;
                }
            }
        }
        g(new ys4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        i17 i17Var;
        int i;
        n07 n07Var = (n07) this.w.get(routingController);
        if (n07Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i2 = asa.i(selectedRoutes);
        int i3 = 0;
        j17 z = asa.z(ji6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(2131689663);
        j17 j17Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    j17Var = new j17(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (j17Var == null) {
            i17Var = new i17(routingController.getId(), string);
            Bundle bundle2 = i17Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            i17Var = new i17(j17Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = i17Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        i17Var.c.clear();
        i17Var.a(z.b());
        ArrayList arrayList = i17Var.b;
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
                    ji6.l("groupMemberId must not be empty");
                    return;
                }
            }
        }
        j17 b = i17Var.b();
        ArrayList i4 = asa.i(routingController.getSelectableRoutes());
        ArrayList i5 = asa.i(routingController.getDeselectableRoutes());
        ys4 ys4Var = (ys4) this.n;
        if (ys4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<j17> list = ys4Var.b;
        if (!list.isEmpty()) {
            for (j17 j17Var2 : list) {
                String d = j17Var2.d();
                if (i2.contains(d)) {
                    i = 3;
                } else {
                    i = 1;
                }
                arrayList2.add(new d27(j17Var2, i, i5.contains(d), i4.contains(d), true));
            }
        }
        n07Var.o = b;
        n07Var.l(b, arrayList2);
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
