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
public final class cmd extends a07 {
    public static final ii6 f = new ii6("MRDiscoveryCallback", null);
    public final ipb e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final zld a = new zld(this);

    public cmd(Context context) {
        this.e = new ipb(context, (byte) 13);
    }

    @Override
    public final void d(f07 f07Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(f07Var, true);
    }

    @Override
    public final void e(f07 f07Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(f07Var, true);
    }

    @Override
    public final void f(f07 f07Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(f07Var, false);
    }

    public final void m() {
        ii6 ii6Var = f;
        ii6Var.b(ig4.n(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        ii6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new ke9(Looper.getMainLooper(), (byte) 3).post(new gld(this, (byte) 1));
        }
    }

    public final void n() {
        ipb ipbVar = this.e;
        h07 h07Var = (h07) ipbVar.c;
        if (h07Var == null) {
            h07Var = h07.d((Context) ipbVar.b);
            ipbVar.c = h07Var;
        }
        h07Var.h(this);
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
                zz6 zz6Var = new zz6(bundle, arrayList);
                if (((tld) this.c.get(str)) == null) {
                    this.c.put(str, new tld(zz6Var));
                }
                ii6 ii6Var = f;
                String a2 = b2e.a(str);
                ii6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                ipb ipbVar2 = this.e;
                h07 h07Var2 = (h07) ipbVar2.c;
                if (h07Var2 == null) {
                    h07Var2 = h07.d((Context) ipbVar2.b);
                    ipbVar2.c = h07Var2;
                }
                h07Var2.a(zz6Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(f07 f07Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        ii6 ii6Var = f;
        ii6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), f07Var);
        synchronized (this.c) {
            ii6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                tld tldVar = (tld) entry.getValue();
                if (f07Var.h(tldVar.b)) {
                    ii6 ii6Var2 = f;
                    if (z) {
                        ii6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = tldVar.a.add(f07Var);
                        if (!remove) {
                            Log.w(ii6Var2.a, ii6Var2.d("Route " + String.valueOf(f07Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        ii6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = tldVar.a.remove(f07Var);
                        if (!remove) {
                            Log.w(ii6Var2.a, ii6Var2.d("Route " + String.valueOf(f07Var) + " already removed from appId " + str, new Object[0]));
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
