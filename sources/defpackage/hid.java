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
public final class hid extends ix6 {
    public static final mf6 f = new mf6("MRDiscoveryCallback", null);
    public final z9b e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final eid a = new eid(this);

    public hid(Context context) {
        this.e = new z9b(context);
    }

    @Override
    public final void d(nx6 nx6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(nx6Var, true);
    }

    @Override
    public final void e(nx6 nx6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(nx6Var, true);
    }

    @Override
    public final void f(nx6 nx6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(nx6Var, false);
    }

    public final void m() {
        mf6 mf6Var = f;
        mf6Var.b(me4.n(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        mf6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new jb9(Looper.getMainLooper(), (byte) 3).post(new lhd(this, (byte) 1));
        }
    }

    public final void n() {
        z9b z9bVar = this.e;
        px6 px6Var = (px6) z9bVar.c;
        if (px6Var == null) {
            px6Var = px6.d((Context) z9bVar.b);
            z9bVar.c = px6Var;
        }
        px6Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = yxd.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                hx6 hx6Var = new hx6(bundle, arrayList);
                if (((yhd) this.c.get(str)) == null) {
                    this.c.put(str, new yhd(hx6Var));
                }
                mf6 mf6Var = f;
                String a2 = yxd.a(str);
                mf6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                z9b z9bVar2 = this.e;
                px6 px6Var2 = (px6) z9bVar2.c;
                if (px6Var2 == null) {
                    px6Var2 = px6.d((Context) z9bVar2.b);
                    z9bVar2.c = px6Var2;
                }
                px6Var2.a(hx6Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(nx6 nx6Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        mf6 mf6Var = f;
        mf6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), nx6Var);
        synchronized (this.c) {
            mf6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                yhd yhdVar = (yhd) entry.getValue();
                if (nx6Var.h(yhdVar.b)) {
                    mf6 mf6Var2 = f;
                    if (z) {
                        mf6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = yhdVar.a.add(nx6Var);
                        if (!remove) {
                            Log.w(mf6Var2.a, mf6Var2.d("Route " + String.valueOf(nx6Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        mf6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = yhdVar.a.remove(nx6Var);
                        if (!remove) {
                            Log.w(mf6Var2.a, mf6Var2.d("Route " + String.valueOf(nx6Var) + " already removed from appId " + str, new Object[0]));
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
                        yhd yhdVar2 = (yhd) this.c.get(d9f.a(str2));
                        if (yhdVar2 == null) {
                            int i = dce.r;
                            z3 = tee.G;
                        } else {
                            LinkedHashSet linkedHashSet = yhdVar2.a;
                            int i2 = dce.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = dce.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                ved.b(hashMap.entrySet());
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
