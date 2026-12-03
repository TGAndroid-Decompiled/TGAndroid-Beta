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
public final class cmd extends b07 {
    public static final ki6 f = new ki6("MRDiscoveryCallback", null);
    public final jpb e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final zld a = new zld(this);

    public cmd(Context context) {
        this.e = new jpb(context, (byte) 13);
    }

    @Override
    public final void d(g07 g07Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(g07Var, true);
    }

    @Override
    public final void e(g07 g07Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(g07Var, true);
    }

    @Override
    public final void f(g07 g07Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(g07Var, false);
    }

    public final void m() {
        ki6 ki6Var = f;
        ki6Var.b(en4.n(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        ki6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new le9(Looper.getMainLooper(), (byte) 3).post(new gld(this, (byte) 1));
        }
    }

    public final void n() {
        jpb jpbVar = this.e;
        i07 i07Var = (i07) jpbVar.c;
        if (i07Var == null) {
            i07Var = i07.d((Context) jpbVar.b);
            jpbVar.c = i07Var;
        }
        i07Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = b2e.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                a07 a07Var = new a07(bundle, arrayList);
                if (((tld) this.c.get(str)) == null) {
                    this.c.put(str, new tld(a07Var));
                }
                ki6 ki6Var = f;
                String a2 = b2e.a(str);
                ki6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                jpb jpbVar2 = this.e;
                i07 i07Var2 = (i07) jpbVar2.c;
                if (i07Var2 == null) {
                    i07Var2 = i07.d((Context) jpbVar2.b);
                    jpbVar2.c = i07Var2;
                }
                i07Var2.a(a07Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(g07 g07Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        ki6 ki6Var = f;
        ki6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), g07Var);
        synchronized (this.c) {
            ki6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                tld tldVar = (tld) entry.getValue();
                if (g07Var.h(tldVar.b)) {
                    ki6 ki6Var2 = f;
                    if (z) {
                        ki6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = tldVar.a.add(g07Var);
                        if (!remove) {
                            Log.w(ki6Var2.a, ki6Var2.d("Route " + String.valueOf(g07Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        ki6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = tldVar.a.remove(g07Var);
                        if (!remove) {
                            Log.w(ki6Var2.a, ki6Var2.d("Route " + String.valueOf(g07Var) + " already removed from appId " + str, new Object[0]));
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
                        tld tldVar2 = (tld) this.c.get(zcf.a(str2));
                        if (tldVar2 == null) {
                            int i = yfe.r;
                            z3 = nie.G;
                        } else {
                            LinkedHashSet linkedHashSet = tldVar2.a;
                            int i2 = yfe.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = yfe.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                pid.b(hashMap.entrySet());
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
