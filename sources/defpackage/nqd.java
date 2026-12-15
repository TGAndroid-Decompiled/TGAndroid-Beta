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
public final class nqd extends i27 {
    public static final cl6 f = new cl6("MRDiscoveryCallback", null);
    public final fza e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final kqd a = new kqd(this);

    public nqd(Context context) {
        this.e = new fza(context, (byte) 16);
    }

    @Override
    public final void d(n27 n27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(n27Var, true);
    }

    @Override
    public final void e(n27 n27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(n27Var, true);
    }

    @Override
    public final void f(n27 n27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(n27Var, false);
    }

    public final void m() {
        cl6 cl6Var = f;
        cl6Var.b(jo4.n(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        cl6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new bi9(Looper.getMainLooper(), (byte) 3).post(new rpd(this, (byte) 1));
        }
    }

    public final void n() {
        fza fzaVar = this.e;
        p27 p27Var = (p27) fzaVar.c;
        if (p27Var == null) {
            p27Var = p27.d((Context) fzaVar.b);
            fzaVar.c = p27Var;
        }
        p27Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = m6e.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                h27 h27Var = new h27(bundle, arrayList);
                if (((eqd) this.c.get(str)) == null) {
                    this.c.put(str, new eqd(h27Var));
                }
                cl6 cl6Var = f;
                String a2 = m6e.a(str);
                cl6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                fza fzaVar2 = this.e;
                p27 p27Var2 = (p27) fzaVar2.c;
                if (p27Var2 == null) {
                    p27Var2 = p27.d((Context) fzaVar2.b);
                    fzaVar2.c = p27Var2;
                }
                p27Var2.a(h27Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(n27 n27Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        cl6 cl6Var = f;
        cl6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), n27Var);
        synchronized (this.c) {
            cl6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                eqd eqdVar = (eqd) entry.getValue();
                if (n27Var.h(eqdVar.b)) {
                    cl6 cl6Var2 = f;
                    if (z) {
                        cl6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = eqdVar.a.add(n27Var);
                        if (!remove) {
                            Log.w(cl6Var2.a, cl6Var2.d("Route " + String.valueOf(n27Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        cl6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = eqdVar.a.remove(n27Var);
                        if (!remove) {
                            Log.w(cl6Var2.a, cl6Var2.d("Route " + String.valueOf(n27Var) + " already removed from appId " + str, new Object[0]));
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
                        eqd eqdVar2 = (eqd) this.c.get(ohf.a(str2));
                        if (eqdVar2 == null) {
                            int i = jke.r;
                            z3 = yme.G;
                        } else {
                            LinkedHashSet linkedHashSet = eqdVar2.a;
                            int i2 = jke.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = jke.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                and.b(hashMap.entrySet());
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
