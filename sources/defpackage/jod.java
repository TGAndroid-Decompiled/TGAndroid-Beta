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
public final class jod extends k17 {
    public static final dk6 f = new dk6("MRDiscoveryCallback", null);
    public final sxa e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final god a = new god(this);

    public jod(Context context) {
        this.e = new sxa(context, (byte) 16);
    }

    @Override
    public final void d(p17 p17Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(p17Var, true);
    }

    @Override
    public final void e(p17 p17Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(p17Var, true);
    }

    @Override
    public final void f(p17 p17Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(p17Var, false);
    }

    public final void m() {
        dk6 dk6Var = f;
        dk6Var.b(ah4.n(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        dk6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new vg9(Looper.getMainLooper(), (byte) 3).post(new nnd(this, (byte) 1));
        }
    }

    public final void n() {
        sxa sxaVar = this.e;
        r17 r17Var = (r17) sxaVar.c;
        if (r17Var == null) {
            r17Var = r17.d((Context) sxaVar.b);
            sxaVar.c = r17Var;
        }
        r17Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = i4e.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                j17 j17Var = new j17(bundle, arrayList);
                if (((aod) this.c.get(str)) == null) {
                    this.c.put(str, new aod(j17Var));
                }
                dk6 dk6Var = f;
                String a2 = i4e.a(str);
                dk6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                sxa sxaVar2 = this.e;
                r17 r17Var2 = (r17) sxaVar2.c;
                if (r17Var2 == null) {
                    r17Var2 = r17.d((Context) sxaVar2.b);
                    sxaVar2.c = r17Var2;
                }
                r17Var2.a(j17Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(p17 p17Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        dk6 dk6Var = f;
        dk6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), p17Var);
        synchronized (this.c) {
            dk6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                aod aodVar = (aod) entry.getValue();
                if (p17Var.h(aodVar.b)) {
                    dk6 dk6Var2 = f;
                    if (z) {
                        dk6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = aodVar.a.add(p17Var);
                        if (!remove) {
                            Log.w(dk6Var2.a, dk6Var2.d("Route " + String.valueOf(p17Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        dk6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = aodVar.a.remove(p17Var);
                        if (!remove) {
                            Log.w(dk6Var2.a, dk6Var2.d("Route " + String.valueOf(p17Var) + " already removed from appId " + str, new Object[0]));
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
                        aod aodVar2 = (aod) this.c.get(jff.a(str2));
                        if (aodVar2 == null) {
                            int i = fie.r;
                            z3 = tke.G;
                        } else {
                            LinkedHashSet linkedHashSet = aodVar2.a;
                            int i2 = fie.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = fie.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                vkd.b(hashMap.entrySet());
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
