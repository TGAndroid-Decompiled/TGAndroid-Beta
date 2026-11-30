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
    public static final mf6 l = new mf6("CastContext", null);
    public static final Object m = new Object();
    public static volatile kd1 n;
    public final Context a;
    public final cfd b;
    public final oca c;
    public final mdd d;
    public final nd1 e;
    public final mb4 f;
    public final fed g;
    public final hid h;
    public final List i;
    public final mld j;
    public final ued k;

    public kd1(Context context, nd1 nd1Var, List list, ekd ekdVar, mb4 mb4Var) {
        ggd ggdVar;
        did didVar;
        akf akfVar;
        akf akfVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = nd1Var;
        this.f = mb4Var;
        this.i = list;
        this.h = new hid(context);
        this.j = ekdVar.e;
        if (!TextUtils.isEmpty(nd1Var.a)) {
            this.k = new ued(context, nd1Var, ekdVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        ued uedVar = this.k;
        if (uedVar != null) {
            hashMap.put(uedVar.b, uedVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ued uedVar2 = (ued) it.next();
                vye.i(uedVar2, "Additional SessionProvider must not be null.");
                String str = uedVar2.b;
                vye.g(str, "Category for SessionProvider must not be null or empty string.");
                vye.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, uedVar2.c);
            }
        }
        nd1Var.G = new c4f(1);
        try {
            cfd a = jed.a(context, nd1Var, ekdVar, hashMap);
            this.b = a;
            try {
                sed sedVar = (sed) a;
                Parcel T = sedVar.T(sedVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    ggdVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof ggd) {
                        ggdVar = (ggd) queryLocalInterface;
                    } else {
                        ggdVar = new s6d(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new mdd(ggdVar);
                try {
                    sed sedVar2 = (sed) a;
                    Parcel T2 = sedVar2.T(sedVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        didVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof did) {
                            didVar = (did) queryLocalInterface2;
                        } else {
                            didVar = new s6d(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    oca ocaVar = new oca(didVar, context);
                    this.c = ocaVar;
                    vye.g("PrecacheManager", "The log tag cannot be null or empty.");
                    mld mldVar = this.j;
                    if (mldVar != null) {
                        mldVar.f = ocaVar;
                        mldVar.c.post(new ykd(mldVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof akf) {
                        akfVar2 = (akf) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            akfVar = new nkf((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            akfVar = new akf(newFixedThreadPool);
                        }
                        akfVar2 = akfVar;
                    }
                    bwd bwdVar = new bwd(context, akfVar2);
                    vye.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = bwdVar.c;
                    bwd.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!bwdVar.f && connectivityManager != null && rr.b(bwdVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            bwdVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), bwdVar.b);
                        bwdVar.f = true;
                    }
                    fed fedVar = new fed();
                    this.g = fedVar;
                    try {
                        sed sedVar3 = (sed) a;
                        Parcel R = sedVar3.R();
                        xnd.d(R, fedVar);
                        sedVar3.V(R, 3);
                        fedVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(nd1Var.x).isEmpty()) {
                            mf6 mf6Var = l;
                            Log.i(mf6Var.a, mf6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            hid hidVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            hidVar.getClass();
                            hid.f.b(me4.n(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(d9f.a(str2));
                            }
                            hid.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(hidVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (hidVar.c) {
                                for (String str3 : linkedHashSet) {
                                    yhd yhdVar = (yhd) hidVar.c.get(d9f.a(str3));
                                    if (yhdVar != null) {
                                        hashMap2.put(str3, yhdVar);
                                    }
                                }
                                hidVar.c.clear();
                                hidVar.c.putAll(hashMap2);
                            }
                            hid.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(hidVar.c.keySet())), new Object[0]);
                            synchronized (hidVar.d) {
                                hidVar.d.clear();
                                hidVar.d.addAll(linkedHashSet);
                            }
                            hidVar.m();
                        }
                        mb4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new ude(this));
                        lmb b = mmb.b();
                        b.a = new dcd(mb4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 5);
                        b.c = new j94[]{wld.d};
                        b.b = false;
                        b.d = (char) 8427;
                        mb4Var.e(0, b.a()).addOnSuccessListener(new pcd(this));
                    } catch (RemoteException e) {
                        bv3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    bv3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                bv3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            bv3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static kd1 c(Context context) {
        vye.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    nd1 castOptions = d.getCastOptions(applicationContext);
                    ?? e15Var = new e15(applicationContext, mb4.u, vn.g, d15.c);
                    try {
                        n = new kd1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new ekd(applicationContext, px6.d(applicationContext), castOptions, e15Var), e15Var);
                    } catch (hi7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            aj4 a = e6d.a(context);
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
            bv3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final hx6 a() {
        vye.e("Must be called from the main thread.");
        try {
            sed sedVar = (sed) this.b;
            Parcel T = sedVar.T(sedVar.R(), 1);
            T.recycle();
            return hx6.b((Bundle) xnd.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", cfd.class.getSimpleName());
            return null;
        }
    }

    public final oca b() {
        vye.e("Must be called from the main thread.");
        return this.c;
    }
}
