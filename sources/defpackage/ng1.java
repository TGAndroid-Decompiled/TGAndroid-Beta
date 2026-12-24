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
public final class ng1 {
    public static final sr6 l = new sr6("CastContext", null);
    public static final Object m = new Object();
    public static volatile ng1 n;
    public final Context a;
    public final h0e b;
    public final xsa c;
    public final uyd d;
    public final qg1 e;
    public final hj4 f;
    public final kzd g;
    public final l3e h;
    public final List i;
    public final p6e j;
    public final zzd k;

    public ng1(Context context, qg1 qg1Var, List list, h5e h5eVar, hj4 hj4Var) {
        l1e l1eVar;
        h3e h3eVar;
        z4g z4gVar;
        z4g z4gVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = qg1Var;
        this.f = hj4Var;
        this.i = list;
        this.h = new l3e(context);
        this.j = h5eVar.e;
        if (!TextUtils.isEmpty(qg1Var.a)) {
            this.k = new zzd(context, qg1Var, h5eVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        zzd zzdVar = this.k;
        if (zzdVar != null) {
            hashMap.put(zzdVar.b, zzdVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzd zzdVar2 = (zzd) it.next();
                zkf.i(zzdVar2, "Additional SessionProvider must not be null.");
                String str = zzdVar2.b;
                zkf.g(str, "Category for SessionProvider must not be null or empty string.");
                zkf.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, zzdVar2.c);
            }
        }
        qg1Var.J = new bpf(1);
        try {
            h0e a = ozd.a(context, qg1Var, h5eVar, hashMap);
            this.b = a;
            try {
                xzd xzdVar = (xzd) a;
                Parcel T = xzdVar.T(xzdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    l1eVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof l1e) {
                        l1eVar = (l1e) queryLocalInterface;
                    } else {
                        l1eVar = new yrd(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new uyd(l1eVar);
                try {
                    xzd xzdVar2 = (xzd) a;
                    Parcel T2 = xzdVar2.T(xzdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        h3eVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof h3e) {
                            h3eVar = (h3e) queryLocalInterface2;
                        } else {
                            h3eVar = new yrd(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    xsa xsaVar = new xsa(h3eVar, context);
                    this.c = xsaVar;
                    zkf.g("PrecacheManager", "The log tag cannot be null or empty.");
                    p6e p6eVar = this.j;
                    if (p6eVar != null) {
                        p6eVar.f = xsaVar;
                        p6eVar.c.post(new b6e(p6eVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof z4g) {
                        z4gVar2 = (z4g) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            z4gVar = new m5g((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            z4gVar = new z4g(newFixedThreadPool);
                        }
                        z4gVar2 = z4gVar;
                    }
                    fhe fheVar = new fhe(context, z4gVar2);
                    zkf.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = fheVar.c;
                    fhe.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!fheVar.f && connectivityManager != null && ue.b(fheVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            fheVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), fheVar.b);
                        fheVar.f = true;
                    }
                    kzd kzdVar = new kzd();
                    this.g = kzdVar;
                    try {
                        xzd xzdVar3 = (xzd) a;
                        Parcel R = xzdVar3.R();
                        a9e.d(R, kzdVar);
                        xzdVar3.V(R, 3);
                        kzdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(qg1Var.x).isEmpty()) {
                            sr6 sr6Var = l;
                            Log.i(sr6Var.a, sr6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            l3e l3eVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            l3eVar.getClass();
                            l3e.f.b(rl4.p(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(tuf.a(str2));
                            }
                            l3e.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(l3eVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (l3eVar.c) {
                                for (String str3 : linkedHashSet) {
                                    c3e c3eVar = (c3e) l3eVar.c.get(tuf.a(str3));
                                    if (c3eVar != null) {
                                        hashMap2.put(str3, c3eVar);
                                    }
                                }
                                l3eVar.c.clear();
                                l3eVar.c.putAll(hashMap2);
                            }
                            l3e.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(l3eVar.c.keySet())), new Object[0]);
                            synchronized (l3eVar.d) {
                                l3eVar.d.clear();
                                l3eVar.d.addAll(linkedHashSet);
                            }
                            l3eVar.m();
                        }
                        hj4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new tld(this, (byte) 10));
                        f4c b = g4c.b();
                        b.a = new hee(hj4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"});
                        b.c = new pg4[]{g7e.d};
                        b.b = false;
                        b.d = (char) 8427;
                        hj4Var.e(0, b.a()).addOnSuccessListener(new v4d(this));
                    } catch (RemoteException e) {
                        hv3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    hv3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                hv3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            hv3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static ng1 c(Context context) {
        zkf.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    qg1 castOptions = d.getCastOptions(applicationContext);
                    ?? bc5Var = new bc5(applicationContext, hj4.u, yp.g, ac5.c);
                    try {
                        n = new ng1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new h5e(applicationContext, v97.d(applicationContext), castOptions, bc5Var), bc5Var);
                    } catch (uu7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            zl0 a = lrd.a(context);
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
            hv3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final n97 a() {
        zkf.e("Must be called from the main thread.");
        try {
            xzd xzdVar = (xzd) this.b;
            Parcel T = xzdVar.T(xzdVar.R(), 1);
            T.recycle();
            return n97.b((Bundle) a9e.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", h0e.class.getSimpleName());
            return null;
        }
    }

    public final xsa b() {
        zkf.e("Must be called from the main thread.");
        return this.c;
    }
}
