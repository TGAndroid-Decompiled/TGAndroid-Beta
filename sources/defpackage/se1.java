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
    public static final ql6 l = new ql6("CastContext", null);
    public static final Object m = new Object();
    public static volatile se1 n;
    public final Context a;
    public final rqd b;
    public final fla c;
    public final bpd d;
    public final ve1 e;
    public final ne4 f;
    public final upd g;
    public final xtd h;
    public final List i;
    public final dxd j;
    public final jqd k;

    public se1(Context context, ve1 ve1Var, List list, vvd vvdVar, ne4 ne4Var) {
        vrd vrdVar;
        ttd ttdVar;
        pvf pvfVar;
        pvf pvfVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = ve1Var;
        this.f = ne4Var;
        this.i = list;
        this.h = new xtd(context);
        this.j = vvdVar.e;
        if (!TextUtils.isEmpty(ve1Var.a)) {
            this.k = new jqd(context, ve1Var, vvdVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        jqd jqdVar = this.k;
        if (jqdVar != null) {
            hashMap.put(jqdVar.b, jqdVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jqd jqdVar2 = (jqd) it.next();
                raf.i(jqdVar2, "Additional SessionProvider must not be null.");
                String str = jqdVar2.b;
                raf.g(str, "Category for SessionProvider must not be null or empty string.");
                raf.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, jqdVar2.c);
            }
        }
        ve1Var.G = new qff(1);
        try {
            rqd a = ypd.a(context, ve1Var, vvdVar, hashMap);
            this.b = a;
            try {
                hqd hqdVar = (hqd) a;
                Parcel T = hqdVar.T(hqdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    vrdVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof vrd) {
                        vrdVar = (vrd) queryLocalInterface;
                    } else {
                        vrdVar = new iid(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new bpd(vrdVar);
                try {
                    hqd hqdVar2 = (hqd) a;
                    Parcel T2 = hqdVar2.T(hqdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        ttdVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof ttd) {
                            ttdVar = (ttd) queryLocalInterface2;
                        } else {
                            ttdVar = new iid(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    fla flaVar = new fla(ttdVar, context);
                    this.c = flaVar;
                    raf.g("PrecacheManager", "The log tag cannot be null or empty.");
                    dxd dxdVar = this.j;
                    if (dxdVar != null) {
                        dxdVar.f = flaVar;
                        dxdVar.c.post(new pwd(dxdVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof pvf) {
                        pvfVar2 = (pvf) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            pvfVar = new cwf((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            pvfVar = new pvf(newFixedThreadPool);
                        }
                        pvfVar2 = pvfVar;
                    }
                    s7e s7eVar = new s7e(context, pvfVar2);
                    raf.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = s7eVar.c;
                    s7e.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!s7eVar.f && connectivityManager != null && td.b(s7eVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            s7eVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), s7eVar.b);
                        s7eVar.f = true;
                    }
                    upd updVar = new upd();
                    this.g = updVar;
                    try {
                        hqd hqdVar3 = (hqd) a;
                        Parcel R = hqdVar3.R();
                        ozd.d(R, updVar);
                        hqdVar3.V(R, 3);
                        updVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(ve1Var.x).isEmpty()) {
                            ql6 ql6Var = l;
                            Log.i(ql6Var.a, ql6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            xtd xtdVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            xtdVar.getClass();
                            xtd.f.b(ho4.n(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(wkf.a(str2));
                            }
                            xtd.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(xtdVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (xtdVar.c) {
                                for (String str3 : linkedHashSet) {
                                    otd otdVar = (otd) xtdVar.c.get(wkf.a(str3));
                                    if (otdVar != null) {
                                        hashMap2.put(str3, otdVar);
                                    }
                                }
                                xtdVar.c.clear();
                                xtdVar.c.putAll(hashMap2);
                            }
                            xtd.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(xtdVar.c.keySet())), new Object[0]);
                            synchronized (xtdVar.d) {
                                xtdVar.d.clear();
                                xtdVar.d.addAll(linkedHashSet);
                            }
                            xtdVar.m();
                        }
                        ne4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new oq9(this, (byte) 25));
                        kwb b = lwb.b();
                        b.a = new dgd(ne4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 10);
                        b.c = new vb4[]{pxd.d};
                        b.b = false;
                        b.d = (char) 8427;
                        ne4Var.e(0, b.a()).addOnSuccessListener(new eod(this));
                    } catch (RemoteException e) {
                        xu3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    xu3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                xu3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            xu3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static se1 c(Context context) {
        raf.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    ve1 castOptions = d.getCastOptions(applicationContext);
                    ?? n65Var = new n65(applicationContext, ne4.u, xo.g, m65.c);
                    try {
                        n = new se1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new vvd(applicationContext, u37.d(applicationContext), castOptions, n65Var), n65Var);
                    } catch (to7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            fl0 a = vhd.a(context);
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
            xu3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final m37 a() {
        raf.e("Must be called from the main thread.");
        try {
            hqd hqdVar = (hqd) this.b;
            Parcel T = hqdVar.T(hqdVar.R(), 1);
            T.recycle();
            return m37.b((Bundle) ozd.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", rqd.class.getSimpleName());
            return null;
        }
    }

    public final fla b() {
        raf.e("Must be called from the main thread.");
        return this.c;
    }
}
