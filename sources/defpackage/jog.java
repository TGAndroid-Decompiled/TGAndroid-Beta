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
public final class jog extends sz6 {
    public static final ii6 f = new ii6("MRDiscoveryCallback", null);
    public final mqg e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final gog a = new gog(this);

    public jog(Context context) {
        this.e = new mqg(context, (byte) 0);
    }

    @Override
    public final void d(xz6 xz6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(xz6Var, true);
    }

    @Override
    public final void e(xz6 xz6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(xz6Var, true);
    }

    @Override
    public final void f(xz6 xz6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(xz6Var, false);
    }

    public final void m() {
        ii6 ii6Var = f;
        ii6Var.b(of4.q(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        ii6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new od9(Looper.getMainLooper(), (byte) 3).post(new nng(this, (byte) 1));
        }
    }

    public final void n() {
        mqg mqgVar = this.e;
        zz6 zz6Var = (zz6) mqgVar.b;
        if (zz6Var == null) {
            zz6Var = zz6.d((Context) mqgVar.a);
            mqgVar.b = zz6Var;
        }
        zz6Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = d7h.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                rz6 rz6Var = new rz6(bundle, arrayList);
                if (((aog) this.c.get(str)) == null) {
                    this.c.put(str, new aog(rz6Var));
                }
                ii6 ii6Var = f;
                String a2 = d7h.a(str);
                ii6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                mqg mqgVar2 = this.e;
                zz6 zz6Var2 = (zz6) mqgVar2.b;
                if (zz6Var2 == null) {
                    zz6Var2 = zz6.d((Context) mqgVar2.a);
                    mqgVar2.b = zz6Var2;
                }
                zz6Var2.a(rz6Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(xz6 xz6Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        ii6 ii6Var = f;
        ii6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), xz6Var);
        synchronized (this.c) {
            ii6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                aog aogVar = (aog) entry.getValue();
                if (xz6Var.h(aogVar.b)) {
                    ii6 ii6Var2 = f;
                    if (z) {
                        ii6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = aogVar.a.add(xz6Var);
                        if (!remove) {
                            Log.w(ii6Var2.a, ii6Var2.d("Route " + String.valueOf(xz6Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        ii6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = aogVar.a.remove(xz6Var);
                        if (!remove) {
                            Log.w(ii6Var2.a, ii6Var2.d("Route " + String.valueOf(xz6Var) + " already removed from appId " + str, new Object[0]));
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
                        aog aogVar2 = (aog) this.c.get(sji.a(str2));
                        if (aogVar2 == null) {
                            int i = cih.r;
                            z3 = qkh.J;
                        } else {
                            LinkedHashSet linkedHashSet = aogVar2.a;
                            int i2 = cih.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = cih.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                xkg.b(hashMap.entrySet());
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
