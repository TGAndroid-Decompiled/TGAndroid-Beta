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
public final class je1 {
    public static final hg6 l = new hg6("CastContext", null);
    public static final Object m = new Object();
    public static volatile je1 n;
    public final Context a;
    public final ofd b;
    public final uca c;
    public final ydd d;
    public final me1 e;
    public final tb4 f;
    public final red g;
    public final tid h;
    public final List i;
    public final yld j;
    public final gfd k;

    public je1(Context context, me1 me1Var, List list, qkd qkdVar, tb4 tb4Var) {
        sgd sgdVar;
        pid pidVar;
        mkf mkfVar;
        mkf mkfVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = me1Var;
        this.f = tb4Var;
        this.i = list;
        this.h = new tid(context);
        this.j = qkdVar.e;
        if (!TextUtils.isEmpty(me1Var.a)) {
            this.k = new gfd(context, me1Var, qkdVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        gfd gfdVar = this.k;
        if (gfdVar != null) {
            hashMap.put(gfdVar.b, gfdVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                gfd gfdVar2 = (gfd) it.next();
                hze.i(gfdVar2, "Additional SessionProvider must not be null.");
                String str = gfdVar2.b;
                hze.g(str, "Category for SessionProvider must not be null or empty string.");
                hze.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, gfdVar2.c);
            }
        }
        me1Var.G = new o4f(1);
        try {
            ofd a = ved.a(context, me1Var, qkdVar, hashMap);
            this.b = a;
            try {
                efd efdVar = (efd) a;
                Parcel T = efdVar.T(efdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    sgdVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof sgd) {
                        sgdVar = (sgd) queryLocalInterface;
                    } else {
                        sgdVar = new e7d(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new ydd(sgdVar);
                try {
                    efd efdVar2 = (efd) a;
                    Parcel T2 = efdVar2.T(efdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        pidVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof pid) {
                            pidVar = (pid) queryLocalInterface2;
                        } else {
                            pidVar = new e7d(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    uca ucaVar = new uca(pidVar, context);
                    this.c = ucaVar;
                    hze.g("PrecacheManager", "The log tag cannot be null or empty.");
                    yld yldVar = this.j;
                    if (yldVar != null) {
                        yldVar.f = ucaVar;
                        yldVar.c.post(new kld(yldVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof mkf) {
                        mkfVar2 = (mkf) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            mkfVar = new zkf((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            mkfVar = new mkf(newFixedThreadPool);
                        }
                        mkfVar2 = mkfVar;
                    }
                    pwd pwdVar = new pwd(context, mkfVar2);
                    hze.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = pwdVar.c;
                    pwd.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!pwdVar.f && connectivityManager != null && rs.b(pwdVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            pwdVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), pwdVar.b);
                        pwdVar.f = true;
                    }
                    red redVar = new red();
                    this.g = redVar;
                    try {
                        efd efdVar3 = (efd) a;
                        Parcel R = efdVar3.R();
                        jod.d(R, redVar);
                        efdVar3.V(R, 3);
                        redVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(me1Var.x).isEmpty()) {
                            hg6 hg6Var = l;
                            Log.i(hg6Var.a, hg6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            tid tidVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            tidVar.getClass();
                            tid.f.b(te4.n(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(p9f.a(str2));
                            }
                            tid.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(tidVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (tidVar.c) {
                                for (String str3 : linkedHashSet) {
                                    kid kidVar = (kid) tidVar.c.get(p9f.a(str3));
                                    if (kidVar != null) {
                                        hashMap2.put(str3, kidVar);
                                    }
                                }
                                tidVar.c.clear();
                                tidVar.c.putAll(hashMap2);
                            }
                            tid.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(tidVar.c.keySet())), new Object[0]);
                            synchronized (tidVar.d) {
                                tidVar.d.clear();
                                tidVar.d.addAll(linkedHashSet);
                            }
                            tidVar.m();
                        }
                        tb4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new obd(this, (byte) 7));
                        xmb b = ymb.b();
                        b.a = new ptd(tb4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"});
                        b.c = new da4[]{kmd.d};
                        b.b = false;
                        b.d = (char) 8427;
                        tb4Var.e(0, b.a()).addOnSuccessListener(new bdd(this));
                    } catch (RemoteException e) {
                        et3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    et3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                et3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            et3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static je1 c(Context context) {
        hze.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    me1 castOptions = d.getCastOptions(applicationContext);
                    ?? z15Var = new z15(applicationContext, tb4.u, xo.g, y15.c);
                    try {
                        n = new je1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new qkd(applicationContext, iy6.d(applicationContext), castOptions, z15Var), z15Var);
                    } catch (dj7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            vk0 a = r6d.a(context);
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
            et3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final ay6 a() {
        hze.e("Must be called from the main thread.");
        try {
            efd efdVar = (efd) this.b;
            Parcel T = efdVar.T(efdVar.R(), 1);
            T.recycle();
            return ay6.b((Bundle) jod.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", ofd.class.getSimpleName());
            return null;
        }
    }

    public final uca b() {
        hze.e("Must be called from the main thread.");
        return this.c;
    }
}
