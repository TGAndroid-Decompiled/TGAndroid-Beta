package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class bqd extends e27 {
    public static final zk6 f = new zk6("MRDiscoveryCallback", null);
    public final jgc e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final ypd a = new ypd(this);

    public bqd(Context context) {
        this.e = new jgc(context, (byte) 14);
    }

    @Override
    public final void d(j27 j27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(j27Var, true);
    }

    @Override
    public final void e(j27 j27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(j27Var, true);
    }

    @Override
    public final void f(j27 j27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(j27Var, false);
    }

    public final void m() {
        zk6 zk6Var = f;
        zk6Var.b(go4.n(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        zk6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new xh9(Looper.getMainLooper(), (byte) 3).post(new fpd(this, (byte) 1));
        }
    }

    public final void n() {
        jgc jgcVar = this.e;
        l27 l27Var = (l27) jgcVar.c;
        if (l27Var == null) {
            l27Var = l27.d((Context) jgcVar.b);
            jgcVar.c = l27Var;
        }
        l27Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = a6e.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                d27 d27Var = new d27(bundle, arrayList);
                if (((spd) this.c.get(str)) == null) {
                    this.c.put(str, new spd(d27Var));
                }
                zk6 zk6Var = f;
                String a2 = a6e.a(str);
                zk6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                jgc jgcVar2 = this.e;
                l27 l27Var2 = (l27) jgcVar2.c;
                if (l27Var2 == null) {
                    l27Var2 = l27.d((Context) jgcVar2.b);
                    jgcVar2.c = l27Var2;
                }
                l27Var2.a(d27Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(j27 j27Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        zk6 zk6Var = f;
        zk6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), j27Var);
        synchronized (this.c) {
            zk6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                spd spdVar = (spd) entry.getValue();
                if (j27Var.h(spdVar.b)) {
                    zk6 zk6Var2 = f;
                    if (z) {
                        zk6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = spdVar.a.add(j27Var);
                        if (!remove) {
                            Log.w(zk6Var2.a, zk6Var2.d("Route " + String.valueOf(j27Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        zk6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = spdVar.a.remove(j27Var);
                        if (!remove) {
                            Log.w(zk6Var2.a, zk6Var2.d("Route " + String.valueOf(j27Var) + " already removed from appId " + str, new Object[0]));
                        }
                    }
                    z2 = remove;
                }
            }
        }
        if (z2) {
            f.b("Invoking callback.onRouteUpdated.", new Object[0]);
            synchronized (this.b) {
                HashMap hashMap = new HashMap();
                synchronized (this.c) {
                    for (String str2 : this.c.keySet()) {
                        spd spdVar2 = (spd) this.c.get(chf.a(str2));
                        if (spdVar2 == null) {
                            int i = xje.r;
                            z3 = mme.G;
                        } else {
                            LinkedHashSet linkedHashSet = spdVar2.a;
                            int i2 = xje.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = xje.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                pmd.b(hashMap.entrySet());
                Iterator it = this.b.iterator();
                if (it.hasNext()) {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            }
        }
    }
}
