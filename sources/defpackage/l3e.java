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
public final class l3e extends o97 {
    public static final sr6 f = new sr6("MRDiscoveryCallback", null);
    public final e6b e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final i3e a = new i3e(this);

    public l3e(Context context) {
        this.e = new e6b(context, (byte) 17);
    }

    @Override
    public final void d(t97 t97Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(t97Var, true);
    }

    @Override
    public final void e(t97 t97Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(t97Var, true);
    }

    @Override
    public final void f(t97 t97Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(t97Var, false);
    }

    public final void m() {
        sr6 sr6Var = f;
        sr6Var.b(rl4.p(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        sr6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new rq9(Looper.getMainLooper(), (byte) 3).post(new p2e(this, (byte) 1));
        }
    }

    public final void n() {
        e6b e6bVar = this.e;
        v97 v97Var = (v97) e6bVar.c;
        if (v97Var == null) {
            v97Var = v97.d((Context) e6bVar.b);
            e6bVar.c = v97Var;
        }
        v97Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = uje.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                n97 n97Var = new n97(bundle, arrayList);
                if (((c3e) this.c.get(str)) == null) {
                    this.c.put(str, new c3e(n97Var));
                }
                sr6 sr6Var = f;
                String a2 = uje.a(str);
                sr6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                e6b e6bVar2 = this.e;
                v97 v97Var2 = (v97) e6bVar2.c;
                if (v97Var2 == null) {
                    v97Var2 = v97.d((Context) e6bVar2.b);
                    e6bVar2.c = v97Var2;
                }
                v97Var2.a(n97Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(t97 t97Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        sr6 sr6Var = f;
        sr6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), t97Var);
        synchronized (this.c) {
            sr6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                c3e c3eVar = (c3e) entry.getValue();
                if (t97Var.h(c3eVar.b)) {
                    sr6 sr6Var2 = f;
                    if (z) {
                        sr6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = c3eVar.a.add(t97Var);
                        if (!remove) {
                            Log.w(sr6Var2.a, sr6Var2.d("Route " + String.valueOf(t97Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        sr6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = c3eVar.a.remove(t97Var);
                        if (!remove) {
                            Log.w(sr6Var2.a, sr6Var2.d("Route " + String.valueOf(t97Var) + " already removed from appId " + str, new Object[0]));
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
                        c3e c3eVar2 = (c3e) this.c.get(tuf.a(str2));
                        if (c3eVar2 == null) {
                            int i = gxe.r;
                            z3 = uze.J;
                        } else {
                            LinkedHashSet linkedHashSet = c3eVar2.a;
                            int i2 = gxe.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = gxe.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                a0e.b(hashMap.entrySet());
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
