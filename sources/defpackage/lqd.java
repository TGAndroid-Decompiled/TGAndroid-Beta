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
public final class lqd extends h27 {
    public static final bl6 f = new bl6("MRDiscoveryCallback", null);
    public final eza e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final iqd a = new iqd(this);

    public lqd(Context context) {
        this.e = new eza(context, (byte) 16);
    }

    @Override
    public final void d(m27 m27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(m27Var, true);
    }

    @Override
    public final void e(m27 m27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(m27Var, true);
    }

    @Override
    public final void f(m27 m27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(m27Var, false);
    }

    public final void m() {
        bl6 bl6Var = f;
        bl6Var.b(io4.n(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        bl6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new ai9(Looper.getMainLooper(), (byte) 3).post(new ppd(this, (byte) 1));
        }
    }

    public final void n() {
        eza ezaVar = this.e;
        o27 o27Var = (o27) ezaVar.c;
        if (o27Var == null) {
            o27Var = o27.d((Context) ezaVar.b);
            ezaVar.c = o27Var;
        }
        o27Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = k6e.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                g27 g27Var = new g27(bundle, arrayList);
                if (((cqd) this.c.get(str)) == null) {
                    this.c.put(str, new cqd(g27Var));
                }
                bl6 bl6Var = f;
                String a2 = k6e.a(str);
                bl6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                eza ezaVar2 = this.e;
                o27 o27Var2 = (o27) ezaVar2.c;
                if (o27Var2 == null) {
                    o27Var2 = o27.d((Context) ezaVar2.b);
                    ezaVar2.c = o27Var2;
                }
                o27Var2.a(g27Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(m27 m27Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        bl6 bl6Var = f;
        bl6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), m27Var);
        synchronized (this.c) {
            bl6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                cqd cqdVar = (cqd) entry.getValue();
                if (m27Var.h(cqdVar.b)) {
                    bl6 bl6Var2 = f;
                    if (z) {
                        bl6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = cqdVar.a.add(m27Var);
                        if (!remove) {
                            Log.w(bl6Var2.a, bl6Var2.d("Route " + String.valueOf(m27Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        bl6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = cqdVar.a.remove(m27Var);
                        if (!remove) {
                            Log.w(bl6Var2.a, bl6Var2.d("Route " + String.valueOf(m27Var) + " already removed from appId " + str, new Object[0]));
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
                        cqd cqdVar2 = (cqd) this.c.get(mhf.a(str2));
                        if (cqdVar2 == null) {
                            int i = hke.r;
                            z3 = wme.G;
                        } else {
                            LinkedHashSet linkedHashSet = cqdVar2.a;
                            int i2 = hke.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = hke.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                ymd.b(hashMap.entrySet());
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
