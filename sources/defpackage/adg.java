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
public final class adg extends j27 {
    public static final el6 f = new el6("MRDiscoveryCallback", null);
    public final ck9 e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final xcg a = new xcg(this);

    public adg(Context context) {
        this.e = new ck9(context, (byte) 23);
    }

    @Override
    public final void d(o27 o27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(o27Var, true);
    }

    @Override
    public final void e(o27 o27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(o27Var, true);
    }

    @Override
    public final void f(o27 o27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(o27Var, false);
    }

    public final void m() {
        el6 el6Var = f;
        el6Var.b(rh4.p(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        el6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new gh9(Looper.getMainLooper(), (byte) 3).post(new ecg(this, (byte) 1));
        }
    }

    public final void n() {
        ck9 ck9Var = this.e;
        q27 q27Var = (q27) ck9Var.c;
        if (q27Var == null) {
            q27Var = q27.d((Context) ck9Var.b);
            ck9Var.c = q27Var;
        }
        q27Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = eug.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                i27 i27Var = new i27(bundle, arrayList);
                if (((rcg) this.c.get(str)) == null) {
                    this.c.put(str, new rcg(i27Var));
                }
                el6 el6Var = f;
                String a2 = eug.a(str);
                el6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                ck9 ck9Var2 = this.e;
                q27 q27Var2 = (q27) ck9Var2.c;
                if (q27Var2 == null) {
                    q27Var2 = q27.d((Context) ck9Var2.b);
                    ck9Var2.c = q27Var2;
                }
                q27Var2.a(i27Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(o27 o27Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        el6 el6Var = f;
        el6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), o27Var);
        synchronized (this.c) {
            el6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                rcg rcgVar = (rcg) entry.getValue();
                if (o27Var.h(rcgVar.b)) {
                    el6 el6Var2 = f;
                    if (z) {
                        el6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = rcgVar.a.add(o27Var);
                        if (!remove) {
                            Log.w(el6Var2.a, el6Var2.d("Route " + String.valueOf(o27Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        el6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = rcgVar.a.remove(o27Var);
                        if (!remove) {
                            Log.w(el6Var2.a, el6Var2.d("Route " + String.valueOf(o27Var) + " already removed from appId " + str, new Object[0]));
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
                        rcg rcgVar2 = (rcg) this.c.get(k5i.a(str2));
                        if (rcgVar2 == null) {
                            int i = u6h.r;
                            z3 = i9h.J;
                        } else {
                            LinkedHashSet linkedHashSet = rcgVar2.a;
                            int i2 = u6h.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = u6h.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                o9g.b(hashMap.entrySet());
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
