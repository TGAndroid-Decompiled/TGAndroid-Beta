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
public final class smf extends g97 {
    public static final lr6 f = new lr6("MRDiscoveryCallback", null);
    public final x5b e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final pmf a = new pmf(this);

    public smf(Context context) {
        this.e = new x5b(context, (byte) 17);
    }

    @Override
    public final void d(l97 l97Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(l97Var, true);
    }

    @Override
    public final void e(l97 l97Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(l97Var, true);
    }

    @Override
    public final void f(l97 l97Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(l97Var, false);
    }

    public final void m() {
        lr6 lr6Var = f;
        lr6Var.b(kl4.p(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        lr6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new lq9(Looper.getMainLooper(), (byte) 3).post(new wlf(this, (byte) 1));
        }
    }

    public final void n() {
        x5b x5bVar = this.e;
        n97 n97Var = (n97) x5bVar.c;
        if (n97Var == null) {
            n97Var = n97.d((Context) x5bVar.b);
            x5bVar.c = n97Var;
        }
        n97Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = f3g.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                f97 f97Var = new f97(bundle, arrayList);
                if (((jmf) this.c.get(str)) == null) {
                    this.c.put(str, new jmf(f97Var));
                }
                lr6 lr6Var = f;
                String a2 = f3g.a(str);
                lr6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                x5b x5bVar2 = this.e;
                n97 n97Var2 = (n97) x5bVar2.c;
                if (n97Var2 == null) {
                    n97Var2 = n97.d((Context) x5bVar2.b);
                    x5bVar2.c = n97Var2;
                }
                n97Var2.a(f97Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(l97 l97Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        lr6 lr6Var = f;
        lr6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), l97Var);
        synchronized (this.c) {
            lr6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                jmf jmfVar = (jmf) entry.getValue();
                if (l97Var.h(jmfVar.b)) {
                    lr6 lr6Var2 = f;
                    if (z) {
                        lr6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = jmfVar.a.add(l97Var);
                        if (!remove) {
                            Log.w(lr6Var2.a, lr6Var2.d("Route " + String.valueOf(l97Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        lr6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = jmfVar.a.remove(l97Var);
                        if (!remove) {
                            Log.w(lr6Var2.a, lr6Var2.d("Route " + String.valueOf(l97Var) + " already removed from appId " + str, new Object[0]));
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
                        jmf jmfVar2 = (jmf) this.c.get(feh.a(str2));
                        if (jmfVar2 == null) {
                            int i = mgg.r;
                            z3 = ajg.J;
                        } else {
                            LinkedHashSet linkedHashSet = jmfVar2.a;
                            int i2 = mgg.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = mgg.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                hjf.b(hashMap.entrySet());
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
