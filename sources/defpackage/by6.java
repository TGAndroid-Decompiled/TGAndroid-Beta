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
public final class by6 extends qz6 {
    public final wx6 H;
    public final f60 I;
    public ArrayList J;
    public final ArrayMap K;
    public final MediaRouter2 r;
    public final ej4 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final ay6 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public by6(Context context, ej4 ej4Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new ay6(this);
        this.H = new wx6(this);
        this.J = new ArrayList();
        this.K = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = ej4Var;
        this.I = new f60(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new zx6(this, (byte) 1);
        } else {
            this.x = new zx6(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(pz6 pz6Var) {
        MediaRouter2.RoutingController routingController;
        if (!(pz6Var instanceof xx6) || (routingController = ((xx6) pz6Var).g) == null) {
            return null;
        }
        return routingController.getId();
    }

    @Override
    public final oz6 c(String str) {
        for (Map.Entry entry : this.w.entrySet()) {
            xx6 xx6Var = (xx6) entry.getValue();
            if (TextUtils.equals(str, xx6Var.f)) {
                return xx6Var;
            }
        }
        return null;
    }

    @Override
    public final pz6 d(String str) {
        return new yx6((String) this.K.get(str), null);
    }

    @Override
    public final pz6 e(String str, String str2) {
        String str3 = (String) this.K.get(str);
        for (xx6 xx6Var : this.w.values()) {
            if (TextUtils.equals(str2, xx6Var.p())) {
                return new yx6(str3, xx6Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new yx6(str3, null);
    }

    @Override
    public final void f(vy6 vy6Var) {
        int i;
        boolean z;
        RouteDiscoveryPreference build;
        if (zz6.c == null) {
            i = 0;
        } else {
            i = zz6.c().B;
        }
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        wx6 wx6Var = this.H;
        ay6 ay6Var = this.y;
        if (i > 0) {
            b07 b07Var = zz6.c().u;
            if (b07Var == null) {
                z = false;
            } else {
                z = b07Var.d;
            }
            if (vy6Var == null) {
                vy6Var = new vy6(rz6.c, false);
            }
            vy6Var.a();
            ArrayList c = vy6Var.b.c();
            if (z) {
                if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
                    c.add("android.media.intent.category.LIVE_AUDIO");
                }
            } else {
                c.remove("android.media.intent.category.LIVE_AUDIO");
            }
            ?? obj = new Object();
            obj.a(c);
            rz6 b = obj.b();
            boolean b2 = vy6Var.b();
            if (b != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("selector", b.a);
                bundle.putBoolean("activeScan", b2);
                MediaRouter2 mediaRouter2 = this.r;
                b.a();
                if (b.b.contains(null)) {
                    yd3.c();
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
                f60 f60Var = this.I;
                mediaRouter2.registerRouteCallback(f60Var, mediaRouter2$RouteCallback, build);
                this.r.registerTransferCallback(f60Var, ay6Var);
                this.r.registerControllerCallback(f60Var, wx6Var);
                return;
            }
            qf6.j("selector must not be null");
            return;
        }
        this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
        this.r.unregisterTransferCallback(ay6Var);
        this.r.unregisterControllerCallback(wx6Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str != null) {
            ArrayList arrayList = this.J;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                MediaRoute2Info f = qf6.f(obj);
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
            MediaRoute2Info f = qf6.f(mediaRoute2Info);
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
            MediaRoute2Info f2 = qf6.f(obj);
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
            MediaRoute2Info f3 = qf6.f(obj2);
            ty6 z = bna.z(f3);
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
                ty6 ty6Var = (ty6) obj3;
                if (ty6Var != null) {
                    if (!arrayList5.contains(ty6Var)) {
                        arrayList5.add(ty6Var);
                    } else {
                        qf6.j("route descriptor already added");
                        return;
                    }
                } else {
                    qf6.j("route must not be null");
                    return;
                }
            }
        }
        g(new lq4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        sy6 sy6Var;
        int i;
        xx6 xx6Var = (xx6) this.w.get(routingController);
        if (xx6Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i2 = bna.i(selectedRoutes);
        int i3 = 0;
        ty6 z = bna.z(qf6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(2131689663);
        ty6 ty6Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    ty6Var = new ty6(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (ty6Var == null) {
            sy6Var = new sy6(routingController.getId(), string);
            Bundle bundle2 = sy6Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            sy6Var = new sy6(ty6Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = sy6Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        sy6Var.c.clear();
        sy6Var.a(z.b());
        ArrayList arrayList = sy6Var.b;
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
                    qf6.j("groupMemberId must not be empty");
                    return;
                }
            }
        }
        ty6 b = sy6Var.b();
        ArrayList i4 = bna.i(routingController.getSelectableRoutes());
        ArrayList i5 = bna.i(routingController.getDeselectableRoutes());
        lq4 lq4Var = (lq4) this.n;
        if (lq4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<ty6> list = lq4Var.b;
        if (!list.isEmpty()) {
            for (ty6 ty6Var2 : list) {
                String d = ty6Var2.d();
                if (i2.contains(d)) {
                    i = 3;
                } else {
                    i = 1;
                }
                arrayList2.add(new nz6(ty6Var2, i, i5.contains(d), i4.contains(d), true));
            }
        }
        xx6Var.o = b;
        xx6Var.l(b, arrayList2);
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
