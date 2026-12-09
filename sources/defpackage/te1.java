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
public final class te1 {
    public static final ek6 l = new ek6("CastContext", null);
    public static final Object m = new Object();
    public static volatile te1 n;
    public final Context a;
    public final kld b;
    public final bia c;
    public final ujd d;
    public final we1 e;
    public final ae4 f;
    public final nkd g;
    public final qod h;
    public final List i;
    public final vrd j;
    public final cld k;

    public te1(Context context, we1 we1Var, List list, nqd nqdVar, ae4 ae4Var) {
        omd omdVar;
        mod modVar;
        iqf iqfVar;
        iqf iqfVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = we1Var;
        this.f = ae4Var;
        this.i = list;
        this.h = new qod(context);
        this.j = nqdVar.e;
        if (!TextUtils.isEmpty(we1Var.a)) {
            this.k = new cld(context, we1Var, nqdVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        cld cldVar = this.k;
        if (cldVar != null) {
            hashMap.put(cldVar.b, cldVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                cld cldVar2 = (cld) it.next();
                o5f.i(cldVar2, "Additional SessionProvider must not be null.");
                String str = cldVar2.b;
                o5f.g(str, "Category for SessionProvider must not be null or empty string.");
                o5f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, cldVar2.c);
            }
        }
        we1Var.G = new kaf(1);
        try {
            kld a = rkd.a(context, we1Var, nqdVar, hashMap);
            this.b = a;
            try {
                ald aldVar = (ald) a;
                Parcel T = aldVar.T(aldVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    omdVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof omd) {
                        omdVar = (omd) queryLocalInterface;
                    } else {
                        omdVar = new add(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new ujd(omdVar);
                try {
                    ald aldVar2 = (ald) a;
                    Parcel T2 = aldVar2.T(aldVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        modVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof mod) {
                            modVar = (mod) queryLocalInterface2;
                        } else {
                            modVar = new add(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    bia biaVar = new bia(modVar, context);
                    this.c = biaVar;
                    o5f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    vrd vrdVar = this.j;
                    if (vrdVar != null) {
                        vrdVar.f = biaVar;
                        vrdVar.c.post(new hrd(vrdVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof iqf) {
                        iqfVar2 = (iqf) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            iqfVar = new vqf((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            iqfVar = new iqf(newFixedThreadPool);
                        }
                        iqfVar2 = iqfVar;
                    }
                    l2e l2eVar = new l2e(context, iqfVar2);
                    o5f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = l2eVar.c;
                    l2e.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!l2eVar.f && connectivityManager != null && td.b(l2eVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            l2eVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), l2eVar.b);
                        l2eVar.f = true;
                    }
                    nkd nkdVar = new nkd();
                    this.g = nkdVar;
                    try {
                        ald aldVar3 = (ald) a;
                        Parcel R = aldVar3.R();
                        fud.d(R, nkdVar);
                        aldVar3.V(R, 3);
                        nkdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(we1Var.x).isEmpty()) {
                            ek6 ek6Var = l;
                            Log.i(ek6Var.a, ek6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            qod qodVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            qodVar.getClass();
                            qod.f.b(bh4.n(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(rff.a(str2));
                            }
                            qod.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(qodVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (qodVar.c) {
                                for (String str3 : linkedHashSet) {
                                    hod hodVar = (hod) qodVar.c.get(rff.a(str3));
                                    if (hodVar != null) {
                                        hashMap2.put(str3, hodVar);
                                    }
                                }
                                qodVar.c.clear();
                                qodVar.c.putAll(hashMap2);
                            }
                            qod.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(qodVar.c.keySet())), new Object[0]);
                            synchronized (qodVar.d) {
                                qodVar.d.clear();
                                qodVar.d.addAll(linkedHashSet);
                            }
                            qodVar.m();
                        }
                        ae4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new cke(this));
                        isb b = jsb.b();
                        b.a = new dk9(ae4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 29);
                        b.c = new ib4[]{isd.d};
                        b.b = false;
                        b.d = (char) 8427;
                        ae4Var.e(0, b.a()).addOnSuccessListener(new xid(this));
                    } catch (RemoteException e) {
                        hu3.e("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    hu3.e("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                hu3.e("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            hu3.e("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static te1 c(Context context) {
        o5f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    we1 castOptions = d.getCastOptions(applicationContext);
                    ?? k55Var = new k55(applicationContext, ae4.u, wo.g, j55.c);
                    try {
                        n = new te1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new nqd(applicationContext, d27.d(applicationContext), castOptions, k55Var), k55Var);
                    } catch (bn7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            e53 a = ncd.a(context);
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
            hu3.e("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final v17 a() {
        o5f.e("Must be called from the main thread.");
        try {
            ald aldVar = (ald) this.b;
            Parcel T = aldVar.T(aldVar.R(), 1);
            T.recycle();
            return v17.b((Bundle) fud.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", kld.class.getSimpleName());
            return null;
        }
    }

    public final bia b() {
        o5f.e("Must be called from the main thread.");
        return this.c;
    }
}
