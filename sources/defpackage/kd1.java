package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import j$.util.DesugarCollections;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.messenger.chromecast.ChromecastOptionsProvider;
public final class kd1 {
    public static final rg6 l = new rg6("CastContext", null);
    public static final Object m = new Object();
    public static volatile kd1 n;
    public final Context a;
    public final ugd b;
    public final uda c;
    public final efd d;
    public final nd1 e;
    public final sb4 f;
    public final xfd g;
    public final zjd h;
    public final List i;
    public final end j;
    public final mgd k;

    public kd1(Context context, nd1 nd1Var, List list, wld wldVar, sb4 sb4Var) {
        yhd yhdVar;
        vjd vjdVar;
        slf slfVar;
        slf slfVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = nd1Var;
        this.f = sb4Var;
        this.i = list;
        this.h = new zjd(context);
        this.j = wldVar.e;
        if (!TextUtils.isEmpty(nd1Var.a)) {
            this.k = new mgd(context, nd1Var, wldVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        mgd mgdVar = this.k;
        if (mgdVar != null) {
            hashMap.put(mgdVar.b, mgdVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                mgd mgdVar2 = (mgd) it.next();
                r0f.i(mgdVar2, "Additional SessionProvider must not be null.");
                String str = mgdVar2.b;
                r0f.g(str, "Category for SessionProvider must not be null or empty string.");
                r0f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, mgdVar2.c);
            }
        }
        nd1Var.G = new u5f(1);
        try {
            ugd a = bgd.a(context, nd1Var, wldVar, hashMap);
            this.b = a;
            try {
                kgd kgdVar = (kgd) a;
                Parcel T = kgdVar.T(kgdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    yhdVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof yhd) {
                        yhdVar = (yhd) queryLocalInterface;
                    } else {
                        yhdVar = new k8d(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new efd(yhdVar);
                try {
                    kgd kgdVar2 = (kgd) a;
                    Parcel T2 = kgdVar2.T(kgdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        vjdVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof vjd) {
                            vjdVar = (vjd) queryLocalInterface2;
                        } else {
                            vjdVar = new k8d(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    uda udaVar = new uda(vjdVar, context);
                    this.c = udaVar;
                    r0f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    end endVar = this.j;
                    if (endVar != null) {
                        endVar.f = udaVar;
                        endVar.c.post(new qmd(endVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof slf) {
                        slfVar2 = (slf) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            slfVar = new fmf((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            slfVar = new slf(newFixedThreadPool);
                        }
                        slfVar2 = slfVar;
                    }
                    vxd vxdVar = new vxd(context, slfVar2);
                    r0f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = vxdVar.c;
                    vxd.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!vxdVar.f && connectivityManager != null && rr.b(vxdVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            vxdVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), vxdVar.b);
                        vxdVar.f = true;
                    }
                    xfd xfdVar = new xfd();
                    this.g = xfdVar;
                    try {
                        kgd kgdVar3 = (kgd) a;
                        Parcel R = kgdVar3.R();
                        ppd.d(R, xfdVar);
                        kgdVar3.V(R, 3);
                        xfdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(nd1Var.x).isEmpty()) {
                            rg6 rg6Var = l;
                            Log.i(rg6Var.a, rg6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            zjd zjdVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            zjdVar.getClass();
                            zjd.f.b(se4.o(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(waf.a(str2));
                            }
                            zjd.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(zjdVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (zjdVar.c) {
                                for (String str3 : linkedHashSet) {
                                    qjd qjdVar = (qjd) zjdVar.c.get(waf.a(str3));
                                    if (qjdVar != null) {
                                        hashMap2.put(str3, qjdVar);
                                    }
                                }
                                zjdVar.c.clear();
                                zjdVar.c.putAll(hashMap2);
                            }
                            zjd.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(zjdVar.c.keySet())), new Object[0]);
                            synchronized (zjdVar.d) {
                                zjdVar.d.clear();
                                zjdVar.d.addAll(linkedHashSet);
                            }
                            zjdVar.m();
                        }
                        sb4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new ucd(this, (byte) 7));
                        tnb b = unb.b();
                        b.a = new vud(sb4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"});
                        b.c = new l94[]{rnd.d};
                        b.b = false;
                        b.d = (char) 8427;
                        sb4Var.e(0, b.a()).addOnSuccessListener(new hed(this));
                    } catch (RemoteException e) {
                        js3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    js3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                js3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            js3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static kd1 c(Context context) {
        r0f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    nd1 castOptions = d.getCastOptions(applicationContext);
                    ?? y15Var = new y15(applicationContext, sb4.u, wn.g, x15.c);
                    try {
                        n = new kd1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new wld(applicationContext, qy6.d(applicationContext), castOptions, y15Var), y15Var);
                    } catch (kj7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            vj0 a = x7d.a(context);
            Bundle bundle = a.a.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle == null) {
                l.c(new Object[0]);
            }
            String string = bundle.getString("com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME");
            if (string != null) {
                return (ChromecastOptionsProvider) Class.forName(string).asSubclass(ChromecastOptionsProvider.class).getDeclaredConstructor(null).newInstance(null);
            }
            throw new IllegalStateException("The fully qualified name of the implementation of OptionsProvider must be provided as a metadata in the AndroidManifest.xml with key com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME.");
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e) {
            js3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final iy6 a() {
        r0f.e("Must be called from the main thread.");
        try {
            kgd kgdVar = (kgd) this.b;
            Parcel T = kgdVar.T(kgdVar.R(), 1);
            T.recycle();
            return iy6.b((Bundle) ppd.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", ugd.class.getSimpleName());
            return null;
        }
    }

    public final uda b() {
        r0f.e("Must be called from the main thread.");
        return this.c;
    }
}
