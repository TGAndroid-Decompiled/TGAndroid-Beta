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
public final class tid extends by6 {
    public static final hg6 f = new hg6("MRDiscoveryCallback", null);
    public final ufb e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final qid a = new qid(this);

    public tid(Context context) {
        this.e = new ufb(context);
    }

    @Override
    public final void d(gy6 gy6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(gy6Var, true);
    }

    @Override
    public final void e(gy6 gy6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(gy6Var, true);
    }

    @Override
    public final void f(gy6 gy6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(gy6Var, false);
    }

    public final void m() {
        hg6 hg6Var = f;
        hg6Var.b(te4.n(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        hg6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new tb9(Looper.getMainLooper(), (byte) 3).post(new xhd(this, (byte) 1));
        }
    }

    public final void n() {
        ufb ufbVar = this.e;
        iy6 iy6Var = (iy6) ufbVar.c;
        if (iy6Var == null) {
            iy6Var = iy6.d((Context) ufbVar.b);
            ufbVar.c = iy6Var;
        }
        iy6Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = myd.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                ay6 ay6Var = new ay6(bundle, arrayList);
                if (((kid) this.c.get(str)) == null) {
                    this.c.put(str, new kid(ay6Var));
                }
                hg6 hg6Var = f;
                String a2 = myd.a(str);
                hg6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                ufb ufbVar2 = this.e;
                iy6 iy6Var2 = (iy6) ufbVar2.c;
                if (iy6Var2 == null) {
                    iy6Var2 = iy6.d((Context) ufbVar2.b);
                    ufbVar2.c = iy6Var2;
                }
                iy6Var2.a(ay6Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(gy6 gy6Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        hg6 hg6Var = f;
        hg6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), gy6Var);
        synchronized (this.c) {
            hg6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                kid kidVar = (kid) entry.getValue();
                if (gy6Var.h(kidVar.b)) {
                    hg6 hg6Var2 = f;
                    if (z) {
                        hg6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = kidVar.a.add(gy6Var);
                        if (!remove) {
                            Log.w(hg6Var2.a, hg6Var2.d("Route " + String.valueOf(gy6Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        hg6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = kidVar.a.remove(gy6Var);
                        if (!remove) {
                            Log.w(hg6Var2.a, hg6Var2.d("Route " + String.valueOf(gy6Var) + " already removed from appId " + str, new Object[0]));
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
                        kid kidVar2 = (kid) this.c.get(p9f.a(str2));
                        if (kidVar2 == null) {
                            int i = rce.r;
                            z3 = gfe.G;
                        } else {
                            LinkedHashSet linkedHashSet = kidVar2.a;
                            int i2 = rce.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = rce.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                hfd.b(hashMap.entrySet());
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
