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
public final class ke1 {
    public static final ii6 l = new ii6("CastContext", null);
    public static final Object m = new Object();
    public static volatile ke1 n;
    public final Context a;
    public final elg b;
    public final tda c;
    public final rjg d;
    public final ne1 e;
    public final fd4 f;
    public final hkg g;
    public final jog h;
    public final List i;
    public final nrg j;
    public final wkg k;

    public ke1(Context context, ne1 ne1Var, List list, eqg eqgVar, fd4 fd4Var) {
        jmg jmgVar;
        fog fogVar;
        spi spiVar;
        spi spiVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = ne1Var;
        this.f = fd4Var;
        this.i = list;
        this.h = new jog(context);
        this.j = eqgVar.e;
        if (!TextUtils.isEmpty(ne1Var.a)) {
            this.k = new wkg(context, ne1Var, eqgVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        wkg wkgVar = this.k;
        if (wkgVar != null) {
            hashMap.put(wkgVar.b, wkgVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                wkg wkgVar2 = (wkg) it.next();
                z6i.i(wkgVar2, "Additional SessionProvider must not be null.");
                String str = wkgVar2.b;
                z6i.g(str, "Category for SessionProvider must not be null or empty string.");
                z6i.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, wkgVar2.c);
            }
        }
        ne1Var.J = new x9i(1);
        try {
            elg a = lkg.a(context, ne1Var, eqgVar, hashMap);
            this.b = a;
            try {
                ukg ukgVar = (ukg) a;
                Parcel T = ukgVar.T(ukgVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    jmgVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof jmg) {
                        jmgVar = (jmg) queryLocalInterface;
                    } else {
                        jmgVar = new ycg(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new rjg(jmgVar);
                try {
                    ukg ukgVar2 = (ukg) a;
                    Parcel T2 = ukgVar2.T(ukgVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        fogVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof fog) {
                            fogVar = (fog) queryLocalInterface2;
                        } else {
                            fogVar = new ycg(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    tda tdaVar = new tda(fogVar, context);
                    this.c = tdaVar;
                    z6i.g("PrecacheManager", "The log tag cannot be null or empty.");
                    nrg nrgVar = this.j;
                    if (nrgVar != null) {
                        nrgVar.f = tdaVar;
                        nrgVar.c.post(new zqg(nrgVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof spi) {
                        spiVar2 = (spi) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            spiVar = new fqi((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            spiVar = new spi(newFixedThreadPool);
                        }
                        spiVar2 = spiVar;
                    }
                    b2h b2hVar = new b2h(context, spiVar2);
                    z6i.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = b2hVar.c;
                    b2h.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!b2hVar.f && connectivityManager != null && re.b(b2hVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            b2hVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), b2hVar.b);
                        b2hVar.f = true;
                    }
                    hkg hkgVar = new hkg();
                    this.g = hkgVar;
                    try {
                        ukg ukgVar3 = (ukg) a;
                        Parcel R = ukgVar3.R();
                        ytg.d(R, hkgVar);
                        ukgVar3.V(R, 3);
                        hkgVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(ne1Var.x).isEmpty()) {
                            ii6 ii6Var = l;
                            Log.i(ii6Var.a, ii6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            jog jogVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            jogVar.getClass();
                            jog.f.b(of4.q(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(sji.a(str2));
                            }
                            jog.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(jogVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (jogVar.c) {
                                for (String str3 : linkedHashSet) {
                                    aog aogVar = (aog) jogVar.c.get(sji.a(str3));
                                    if (aogVar != null) {
                                        hashMap2.put(str3, aogVar);
                                    }
                                }
                                jogVar.c.clear();
                                jogVar.c.putAll(hashMap2);
                            }
                            jog.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(jogVar.c.keySet())), new Object[0]);
                            synchronized (jogVar.d) {
                                jogVar.d.clear();
                                jogVar.d.addAll(linkedHashSet);
                            }
                            jogVar.m();
                        }
                        fd4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new y6g(this, (byte) 9));
                        wqe b = xqe.b();
                        b.a = new kig(fd4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 5);
                        b.c = new sa4[]{lsg.d};
                        b.b = false;
                        b.d = (char) 8427;
                        fd4Var.e(0, b.a()).addOnSuccessListener(new pqf(this));
                    } catch (RemoteException e) {
                        lq3.e("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    lq3.e("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                lq3.e("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            lq3.e("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static ke1 c(Context context) {
        z6i.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    ne1 castOptions = d.getCastOptions(applicationContext);
                    ?? z45Var = new z45(applicationContext, fd4.u, lp.g, y45.c);
                    try {
                        n = new ke1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new eqg(applicationContext, zz6.d(applicationContext), castOptions, z45Var), z45Var);
                    } catch (mk7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            ml0 a = kcg.a(context);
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
            lq3.e("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final rz6 a() {
        z6i.e("Must be called from the main thread.");
        try {
            ukg ukgVar = (ukg) this.b;
            Parcel T = ukgVar.T(ukgVar.R(), 1);
            T.recycle();
            return rz6.b((Bundle) ytg.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", elg.class.getSimpleName());
            return null;
        }
    }

    public final tda b() {
        z6i.e("Must be called from the main thread.");
        return this.c;
    }
}
