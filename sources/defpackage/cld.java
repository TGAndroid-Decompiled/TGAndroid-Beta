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
public final class cld extends iz6 {
    public static final ph6 f = new ph6("MRDiscoveryCallback", null);
    public final whb e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final zkd a = new zkd(this);

    public cld(Context context) {
        this.e = new whb(context);
    }

    @Override
    public final void d(nz6 nz6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(nz6Var, true);
    }

    @Override
    public final void e(nz6 nz6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(nz6Var, true);
    }

    @Override
    public final void f(nz6 nz6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(nz6Var, false);
    }

    public final void m() {
        ph6 ph6Var = f;
        ph6Var.b(of4.o(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        ph6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new ud9(Looper.getMainLooper(), (byte) 3).post(new gkd(this, (byte) 1));
        }
    }

    public final void n() {
        whb whbVar = this.e;
        pz6 pz6Var = (pz6) whbVar.c;
        if (pz6Var == null) {
            pz6Var = pz6.d((Context) whbVar.b);
            whbVar.c = pz6Var;
        }
        pz6Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = b1e.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                hz6 hz6Var = new hz6(bundle, arrayList);
                if (((tkd) this.c.get(str)) == null) {
                    this.c.put(str, new tkd(hz6Var));
                }
                ph6 ph6Var = f;
                String a2 = b1e.a(str);
                ph6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                whb whbVar2 = this.e;
                pz6 pz6Var2 = (pz6) whbVar2.c;
                if (pz6Var2 == null) {
                    pz6Var2 = pz6.d((Context) whbVar2.b);
                    whbVar2.c = pz6Var2;
                }
                pz6Var2.a(hz6Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(nz6 nz6Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        ph6 ph6Var = f;
        ph6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), nz6Var);
        synchronized (this.c) {
            ph6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                tkd tkdVar = (tkd) entry.getValue();
                if (nz6Var.h(tkdVar.b)) {
                    ph6 ph6Var2 = f;
                    if (z) {
                        ph6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = tkdVar.a.add(nz6Var);
                        if (!remove) {
                            Log.w(ph6Var2.a, ph6Var2.d("Route " + String.valueOf(nz6Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        ph6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = tkdVar.a.remove(nz6Var);
                        if (!remove) {
                            Log.w(ph6Var2.a, ph6Var2.d("Route " + String.valueOf(nz6Var) + " already removed from appId " + str, new Object[0]));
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
                        tkd tkdVar2 = (tkd) this.c.get(zbf.a(str2));
                        if (tkdVar2 == null) {
                            int i = zee.r;
                            z3 = ohe.G;
                        } else {
                            LinkedHashSet linkedHashSet = tkdVar2.a;
                            int i2 = zee.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = zee.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                qhd.b(hashMap.entrySet());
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
