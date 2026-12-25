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
public final class lg1 {
    public static final pr6 l = new pr6("CastContext", null);
    public static final Object m = new Object();
    public static volatile lg1 n;
    public final Context a;
    public final yyd b;
    public final xra c;
    public final lxd d;
    public final og1 e;
    public final fj4 f;
    public final byd g;
    public final c2e h;
    public final List i;
    public final g5e j;
    public final qyd k;

    public lg1(Context context, og1 og1Var, List list, y3e y3eVar, fj4 fj4Var) {
        c0e c0eVar;
        y1e y1eVar;
        q3g q3gVar;
        q3g q3gVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = og1Var;
        this.f = fj4Var;
        this.i = list;
        this.h = new c2e(context);
        this.j = y3eVar.e;
        if (!TextUtils.isEmpty(og1Var.a)) {
            this.k = new qyd(context, og1Var, y3eVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        qyd qydVar = this.k;
        if (qydVar != null) {
            hashMap.put(qydVar.b, qydVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                qyd qydVar2 = (qyd) it.next();
                rjf.i(qydVar2, "Additional SessionProvider must not be null.");
                String str = qydVar2.b;
                rjf.g(str, "Category for SessionProvider must not be null or empty string.");
                rjf.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, qydVar2.c);
            }
        }
        og1Var.J = new snf(1);
        try {
            yyd a = fyd.a(context, og1Var, y3eVar, hashMap);
            this.b = a;
            try {
                oyd oydVar = (oyd) a;
                Parcel T = oydVar.T(oydVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    c0eVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof c0e) {
                        c0eVar = (c0e) queryLocalInterface;
                    } else {
                        c0eVar = new pqd(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new lxd(c0eVar);
                try {
                    oyd oydVar2 = (oyd) a;
                    Parcel T2 = oydVar2.T(oydVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        y1eVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof y1e) {
                            y1eVar = (y1e) queryLocalInterface2;
                        } else {
                            y1eVar = new pqd(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    xra xraVar = new xra(y1eVar, context);
                    this.c = xraVar;
                    rjf.g("PrecacheManager", "The log tag cannot be null or empty.");
                    g5e g5eVar = this.j;
                    if (g5eVar != null) {
                        g5eVar.f = xraVar;
                        g5eVar.c.post(new s4e(g5eVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof q3g) {
                        q3gVar2 = (q3g) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            q3gVar = new d4g((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            q3gVar = new q3g(newFixedThreadPool);
                        }
                        q3gVar2 = q3gVar;
                    }
                    wfe wfeVar = new wfe(context, q3gVar2);
                    rjf.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = wfeVar.c;
                    wfe.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!wfeVar.f && connectivityManager != null && ue.b(wfeVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            wfeVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), wfeVar.b);
                        wfeVar.f = true;
                    }
                    byd bydVar = new byd();
                    this.g = bydVar;
                    try {
                        oyd oydVar3 = (oyd) a;
                        Parcel R = oydVar3.R();
                        r7e.d(R, bydVar);
                        oydVar3.V(R, 3);
                        bydVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(og1Var.x).isEmpty()) {
                            pr6 pr6Var = l;
                            Log.i(pr6Var.a, pr6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            c2e c2eVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            c2eVar.getClass();
                            c2e.f.b(pl4.p(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(ltf.a(str2));
                            }
                            c2e.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(c2eVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (c2eVar.c) {
                                for (String str3 : linkedHashSet) {
                                    t1e t1eVar = (t1e) c2eVar.c.get(ltf.a(str3));
                                    if (t1eVar != null) {
                                        hashMap2.put(str3, t1eVar);
                                    }
                                }
                                c2eVar.c.clear();
                                c2eVar.c.putAll(hashMap2);
                            }
                            c2e.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(c2eVar.c.keySet())), new Object[0]);
                            synchronized (c2eVar.d) {
                                c2eVar.d.clear();
                                c2eVar.d.addAll(linkedHashSet);
                            }
                            c2eVar.m();
                        }
                        fj4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new kkd(this, (byte) 10));
                        z2c b = a3c.b();
                        b.a = new yce(fj4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"});
                        b.c = new ng4[]{y5e.d};
                        b.b = false;
                        b.d = (char) 8427;
                        fj4Var.e(0, b.a()).addOnSuccessListener(new k3d(this));
                    } catch (RemoteException e) {
                        fv3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    fv3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                fv3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            fv3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static lg1 c(Context context) {
        rjf.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    og1 castOptions = d.getCastOptions(applicationContext);
                    ?? yb5Var = new yb5(applicationContext, fj4.u, yp.g, xb5.c);
                    try {
                        n = new lg1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new y3e(applicationContext, g97.d(applicationContext), castOptions, yb5Var), yb5Var);
                    } catch (gu7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            zl0 a = cqd.a(context);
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
            fv3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final y87 a() {
        rjf.e("Must be called from the main thread.");
        try {
            oyd oydVar = (oyd) this.b;
            Parcel T = oydVar.T(oydVar.R(), 1);
            T.recycle();
            return y87.b((Bundle) r7e.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", yyd.class.getSimpleName());
            return null;
        }
    }

    public final xra b() {
        rjf.e("Must be called from the main thread.");
        return this.c;
    }
}
