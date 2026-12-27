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
public final class hg1 {
    public static final lr6 l = new lr6("CastContext", null);
    public static final Object m = new Object();
    public static volatile hg1 n;
    public final Context a;
    public final ojf b;
    public final psa c;
    public final bif d;
    public final kg1 e;
    public final aj4 f;
    public final rif g;
    public final smf h;
    public final List i;
    public final wpf j;
    public final gjf k;

    public hg1(Context context, kg1 kg1Var, List list, oof oofVar, aj4 aj4Var) {
        skf skfVar;
        omf omfVar;
        foh fohVar;
        foh fohVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = kg1Var;
        this.f = aj4Var;
        this.i = list;
        this.h = new smf(context);
        this.j = oofVar.e;
        if (!TextUtils.isEmpty(kg1Var.a)) {
            this.k = new gjf(context, kg1Var, oofVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        gjf gjfVar = this.k;
        if (gjfVar != null) {
            hashMap.put(gjfVar.b, gjfVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                gjf gjfVar2 = (gjf) it.next();
                g4h.i(gjfVar2, "Additional SessionProvider must not be null.");
                String str = gjfVar2.b;
                g4h.g(str, "Category for SessionProvider must not be null or empty string.");
                g4h.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, gjfVar2.c);
            }
        }
        kg1Var.J = new i8h(1);
        try {
            ojf a = vif.a(context, kg1Var, oofVar, hashMap);
            this.b = a;
            try {
                ejf ejfVar = (ejf) a;
                Parcel T = ejfVar.T(ejfVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    skfVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof skf) {
                        skfVar = (skf) queryLocalInterface;
                    } else {
                        skfVar = new ebf(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new bif(skfVar);
                try {
                    ejf ejfVar2 = (ejf) a;
                    Parcel T2 = ejfVar2.T(ejfVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        omfVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof omf) {
                            omfVar = (omf) queryLocalInterface2;
                        } else {
                            omfVar = new ebf(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    psa psaVar = new psa(omfVar, context);
                    this.c = psaVar;
                    g4h.g("PrecacheManager", "The log tag cannot be null or empty.");
                    wpf wpfVar = this.j;
                    if (wpfVar != null) {
                        wpfVar.f = psaVar;
                        wpfVar.c.post(new ipf(wpfVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof foh) {
                        fohVar2 = (foh) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            fohVar = new soh((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            fohVar = new foh(newFixedThreadPool);
                        }
                        fohVar2 = fohVar;
                    }
                    l0g l0gVar = new l0g(context, fohVar2);
                    g4h.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = l0gVar.c;
                    l0g.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!l0gVar.f && connectivityManager != null && te.b(l0gVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            l0gVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), l0gVar.b);
                        l0gVar.f = true;
                    }
                    rif rifVar = new rif();
                    this.g = rifVar;
                    try {
                        ejf ejfVar3 = (ejf) a;
                        Parcel R = ejfVar3.R();
                        hsf.d(R, rifVar);
                        ejfVar3.V(R, 3);
                        rifVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(kg1Var.x).isEmpty()) {
                            lr6 lr6Var = l;
                            Log.i(lr6Var.a, lr6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            smf smfVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            smfVar.getClass();
                            smf.f.b(kl4.p(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(feh.a(str2));
                            }
                            smf.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(smfVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (smfVar.c) {
                                for (String str3 : linkedHashSet) {
                                    jmf jmfVar = (jmf) smfVar.c.get(feh.a(str3));
                                    if (jmfVar != null) {
                                        hashMap2.put(str3, jmfVar);
                                    }
                                }
                                smfVar.c.clear();
                                smfVar.c.putAll(hashMap2);
                            }
                            smf.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(smfVar.c.keySet())), new Object[0]);
                            synchronized (smfVar.d) {
                                smfVar.d.clear();
                                smfVar.d.addAll(linkedHashSet);
                            }
                            smfVar.m();
                        }
                        aj4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new rff(this, (byte) 6));
                        knd b = lnd.b();
                        b.a = new tgf(aj4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 5);
                        b.c = new ig4[]{oqf.d};
                        b.b = false;
                        b.d = (char) 8427;
                        aj4Var.e(0, b.a()).addOnSuccessListener(new boe(this));
                    } catch (RemoteException e) {
                        bv3.e("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    bv3.e("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                bv3.e("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            bv3.e("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static hg1 c(Context context) {
        g4h.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    kg1 castOptions = d.getCastOptions(applicationContext);
                    ?? vb5Var = new vb5(applicationContext, aj4.u, wp.g, ub5.c);
                    try {
                        n = new hg1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new oof(applicationContext, n97.d(applicationContext), castOptions, vb5Var), vb5Var);
                    } catch (qu7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            wl0 a = qaf.a(context);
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
            bv3.e("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final f97 a() {
        g4h.e("Must be called from the main thread.");
        try {
            ejf ejfVar = (ejf) this.b;
            Parcel T = ejfVar.T(ejfVar.R(), 1);
            T.recycle();
            return f97.b((Bundle) hsf.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", ojf.class.getSimpleName());
            return null;
        }
    }

    public final psa b() {
        g4h.e("Must be called from the main thread.");
        return this.c;
    }
}
