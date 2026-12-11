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
public final class se1 {
    public static final dk6 l = new dk6("CastContext", null);
    public static final Object m = new Object();
    public static volatile se1 n;
    public final Context a;
    public final dld b;
    public final tha c;
    public final mjd d;
    public final ve1 e;
    public final zd4 f;
    public final fkd g;
    public final jod h;
    public final List i;
    public final prd j;
    public final ukd k;

    public se1(Context context, ve1 ve1Var, List list, gqd gqdVar, zd4 zd4Var) {
        hmd hmdVar;
        fod fodVar;
        aqf aqfVar;
        aqf aqfVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = ve1Var;
        this.f = zd4Var;
        this.i = list;
        this.h = new jod(context);
        this.j = gqdVar.e;
        if (!TextUtils.isEmpty(ve1Var.a)) {
            this.k = new ukd(context, ve1Var, gqdVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        ukd ukdVar = this.k;
        if (ukdVar != null) {
            hashMap.put(ukdVar.b, ukdVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ukd ukdVar2 = (ukd) it.next();
                f5f.i(ukdVar2, "Additional SessionProvider must not be null.");
                String str = ukdVar2.b;
                f5f.g(str, "Category for SessionProvider must not be null or empty string.");
                f5f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, ukdVar2.c);
            }
        }
        ve1Var.G = new baf(1);
        try {
            dld a = jkd.a(context, ve1Var, gqdVar, hashMap);
            this.b = a;
            try {
                skd skdVar = (skd) a;
                Parcel T = skdVar.T(skdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    hmdVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof hmd) {
                        hmdVar = (hmd) queryLocalInterface;
                    } else {
                        hmdVar = new tcd(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new mjd(hmdVar);
                try {
                    skd skdVar2 = (skd) a;
                    Parcel T2 = skdVar2.T(skdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        fodVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof fod) {
                            fodVar = (fod) queryLocalInterface2;
                        } else {
                            fodVar = new tcd(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    tha thaVar = new tha(fodVar, context);
                    this.c = thaVar;
                    f5f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    prd prdVar = this.j;
                    if (prdVar != null) {
                        prdVar.f = thaVar;
                        prdVar.c.post(new ard(prdVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof aqf) {
                        aqfVar2 = (aqf) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            aqfVar = new nqf((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            aqfVar = new aqf(newFixedThreadPool);
                        }
                        aqfVar2 = aqfVar;
                    }
                    e2e e2eVar = new e2e(context, aqfVar2);
                    f5f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = e2eVar.c;
                    e2e.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!e2eVar.f && connectivityManager != null && sd.b(e2eVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            e2eVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), e2eVar.b);
                        e2eVar.f = true;
                    }
                    fkd fkdVar = new fkd();
                    this.g = fkdVar;
                    try {
                        skd skdVar3 = (skd) a;
                        Parcel R = skdVar3.R();
                        ztd.d(R, fkdVar);
                        skdVar3.V(R, 3);
                        fkdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(ve1Var.x).isEmpty()) {
                            dk6 dk6Var = l;
                            Log.i(dk6Var.a, dk6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            jod jodVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            jodVar.getClass();
                            jod.f.b(ah4.n(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(jff.a(str2));
                            }
                            jod.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(jodVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (jodVar.c) {
                                for (String str3 : linkedHashSet) {
                                    aod aodVar = (aod) jodVar.c.get(jff.a(str3));
                                    if (aodVar != null) {
                                        hashMap2.put(str3, aodVar);
                                    }
                                }
                                jodVar.c.clear();
                                jodVar.c.putAll(hashMap2);
                            }
                            jod.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(jodVar.c.keySet())), new Object[0]);
                            synchronized (jodVar.d) {
                                jodVar.d.clear();
                                jodVar.d.addAll(linkedHashSet);
                            }
                            jodVar.m();
                        }
                        zd4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new lrd(this));
                        esb b = fsb.b();
                        b.a = new uj9(zd4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 28);
                        b.c = new hb4[]{csd.d};
                        b.b = false;
                        b.d = (char) 8427;
                        zd4Var.e(0, b.a()).addOnSuccessListener(new pid(this));
                    } catch (RemoteException e) {
                        fu3.e("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    fu3.e("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                fu3.e("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            fu3.e("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static se1 c(Context context) {
        f5f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    ve1 castOptions = d.getCastOptions(applicationContext);
                    ?? k55Var = new k55(applicationContext, zd4.u, wo.g, j55.c);
                    try {
                        n = new se1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new gqd(applicationContext, r17.d(applicationContext), castOptions, k55Var), k55Var);
                    } catch (om7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            c53 a = fcd.a(context);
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
            fu3.e("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final j17 a() {
        f5f.e("Must be called from the main thread.");
        try {
            skd skdVar = (skd) this.b;
            Parcel T = skdVar.T(skdVar.R(), 1);
            T.recycle();
            return j17.b((Bundle) ztd.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", dld.class.getSimpleName());
            return null;
        }
    }

    public final tha b() {
        f5f.e("Must be called from the main thread.");
        return this.c;
    }
}
