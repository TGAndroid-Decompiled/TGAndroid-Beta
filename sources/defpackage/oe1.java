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
public final class oe1 {
    public static final zi6 l = new zi6("CastContext", null);
    public static final Object m = new Object();
    public static volatile oe1 n;
    public final Context a;
    public final rkd b;
    public final gha c;
    public final bjd d;
    public final re1 e;
    public final wd4 f;
    public final ujd g;
    public final xnd h;
    public final List i;
    public final drd j;
    public final jkd k;

    public oe1(Context context, re1 re1Var, List list, upd updVar, wd4 wd4Var) {
        vld vldVar;
        tnd tndVar;
        ppf ppfVar;
        ppf ppfVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = re1Var;
        this.f = wd4Var;
        this.i = list;
        this.h = new xnd(context);
        this.j = updVar.e;
        if (!TextUtils.isEmpty(re1Var.a)) {
            this.k = new jkd(context, re1Var, updVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        jkd jkdVar = this.k;
        if (jkdVar != null) {
            hashMap.put(jkdVar.b, jkdVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jkd jkdVar2 = (jkd) it.next();
                r4f.i(jkdVar2, "Additional SessionProvider must not be null.");
                String str = jkdVar2.b;
                r4f.g(str, "Category for SessionProvider must not be null or empty string.");
                r4f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, jkdVar2.c);
            }
        }
        re1Var.G = new q9f(1);
        try {
            rkd a = yjd.a(context, re1Var, updVar, hashMap);
            this.b = a;
            try {
                hkd hkdVar = (hkd) a;
                Parcel T = hkdVar.T(hkdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    vldVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof vld) {
                        vldVar = (vld) queryLocalInterface;
                    } else {
                        vldVar = new hcd(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new bjd(vldVar);
                try {
                    hkd hkdVar2 = (hkd) a;
                    Parcel T2 = hkdVar2.T(hkdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        tndVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof tnd) {
                            tndVar = (tnd) queryLocalInterface2;
                        } else {
                            tndVar = new hcd(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    gha ghaVar = new gha(tndVar, context);
                    this.c = ghaVar;
                    r4f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    drd drdVar = this.j;
                    if (drdVar != null) {
                        drdVar.f = ghaVar;
                        drdVar.c.post(new oqd(drdVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof ppf) {
                        ppfVar2 = (ppf) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            ppfVar = new cqf((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            ppfVar = new ppf(newFixedThreadPool);
                        }
                        ppfVar2 = ppfVar;
                    }
                    s1e s1eVar = new s1e(context, ppfVar2);
                    r4f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = s1eVar.c;
                    s1e.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!s1eVar.f && connectivityManager != null && js.b(s1eVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            s1eVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), s1eVar.b);
                        s1eVar.f = true;
                    }
                    ujd ujdVar = new ujd();
                    this.g = ujdVar;
                    try {
                        hkd hkdVar3 = (hkd) a;
                        Parcel R = hkdVar3.R();
                        ntd.d(R, ujdVar);
                        hkdVar3.V(R, 3);
                        ujdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(re1Var.x).isEmpty()) {
                            zi6 zi6Var = l;
                            Log.i(zi6Var.a, zi6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            xnd xndVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            xndVar.getClass();
                            xnd.f.b(xg4.n(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(xef.a(str2));
                            }
                            xnd.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(xndVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (xndVar.c) {
                                for (String str3 : linkedHashSet) {
                                    ond ondVar = (ond) xndVar.c.get(xef.a(str3));
                                    if (ondVar != null) {
                                        hashMap2.put(str3, ondVar);
                                    }
                                }
                                xndVar.c.clear();
                                xndVar.c.putAll(hashMap2);
                            }
                            xnd.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(xndVar.c.keySet())), new Object[0]);
                            synchronized (xndVar.d) {
                                xndVar.d.clear();
                                xndVar.d.addAll(linkedHashSet);
                            }
                            xndVar.m();
                        }
                        wd4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new rgd(this, (byte) 7));
                        nrb b = orb.b();
                        b.a = new sg9(wd4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 28);
                        b.c = new eb4[]{qrd.d};
                        b.b = false;
                        b.d = (char) 8427;
                        wd4Var.e(0, b.a()).addOnSuccessListener(new eid(this));
                    } catch (RemoteException e) {
                        du3.e("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    du3.e("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                du3.e("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            du3.e("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static oe1 c(Context context) {
        r4f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    re1 castOptions = d.getCastOptions(applicationContext);
                    ?? g45Var = new g45(applicationContext, wd4.u, po.g, f45.c);
                    try {
                        n = new oe1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new upd(applicationContext, z07.d(applicationContext), castOptions, g45Var), g45Var);
                    } catch (vl7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            x73 a = ubd.a(context);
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
            du3.e("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final r07 a() {
        r4f.e("Must be called from the main thread.");
        try {
            hkd hkdVar = (hkd) this.b;
            Parcel T = hkdVar.T(hkdVar.R(), 1);
            T.recycle();
            return r07.b((Bundle) ntd.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", rkd.class.getSimpleName());
            return null;
        }
    }

    public final gha b() {
        r4f.e("Must be called from the main thread.");
        return this.c;
    }
}
