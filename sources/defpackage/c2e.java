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
public final class c2e extends z87 {
    public static final pr6 f = new pr6("MRDiscoveryCallback", null);
    public final f5b e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final z1e a = new z1e(this);

    public c2e(Context context) {
        this.e = new f5b(context, (byte) 17);
    }

    @Override
    public final void d(e97 e97Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(e97Var, true);
    }

    @Override
    public final void e(e97 e97Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(e97Var, true);
    }

    @Override
    public final void f(e97 e97Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(e97Var, false);
    }

    public final void m() {
        pr6 pr6Var = f;
        pr6Var.b(pl4.p(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        pr6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new rp9(Looper.getMainLooper(), (byte) 3).post(new g1e(this, (byte) 1));
        }
    }

    public final void n() {
        f5b f5bVar = this.e;
        g97 g97Var = (g97) f5bVar.c;
        if (g97Var == null) {
            g97Var = g97.d((Context) f5bVar.b);
            f5bVar.c = g97Var;
        }
        g97Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = qie.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                y87 y87Var = new y87(bundle, arrayList);
                if (((t1e) this.c.get(str)) == null) {
                    this.c.put(str, new t1e(y87Var));
                }
                pr6 pr6Var = f;
                String a2 = qie.a(str);
                pr6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                f5b f5bVar2 = this.e;
                g97 g97Var2 = (g97) f5bVar2.c;
                if (g97Var2 == null) {
                    g97Var2 = g97.d((Context) f5bVar2.b);
                    f5bVar2.c = g97Var2;
                }
                g97Var2.a(y87Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(e97 e97Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        pr6 pr6Var = f;
        pr6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), e97Var);
        synchronized (this.c) {
            pr6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                t1e t1eVar = (t1e) entry.getValue();
                if (e97Var.h(t1eVar.b)) {
                    pr6 pr6Var2 = f;
                    if (z) {
                        pr6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = t1eVar.a.add(e97Var);
                        if (!remove) {
                            Log.w(pr6Var2.a, pr6Var2.d("Route " + String.valueOf(e97Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        pr6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = t1eVar.a.remove(e97Var);
                        if (!remove) {
                            Log.w(pr6Var2.a, pr6Var2.d("Route " + String.valueOf(e97Var) + " already removed from appId " + str, new Object[0]));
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
                        t1e t1eVar2 = (t1e) this.c.get(ltf.a(str2));
                        if (t1eVar2 == null) {
                            int i = xve.r;
                            z3 = lye.J;
                        } else {
                            LinkedHashSet linkedHashSet = t1eVar2.a;
                            int i2 = xve.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = xve.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                ryd.b(hashMap.entrySet());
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
