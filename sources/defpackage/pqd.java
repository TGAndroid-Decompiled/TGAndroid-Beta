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
public final class pqd extends k27 {
    public static final el6 f = new el6("MRDiscoveryCallback", null);
    public final hza e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final mqd a = new mqd(this);

    public pqd(Context context) {
        this.e = new hza(context, (byte) 16);
    }

    @Override
    public final void d(p27 p27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(p27Var, true);
    }

    @Override
    public final void e(p27 p27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(p27Var, true);
    }

    @Override
    public final void f(p27 p27Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(p27Var, false);
    }

    public final void m() {
        el6 el6Var = f;
        el6Var.b(jo4.n(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        el6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new di9(Looper.getMainLooper(), (byte) 3).post(new tpd(this, (byte) 1));
        }
    }

    public final void n() {
        hza hzaVar = this.e;
        r27 r27Var = (r27) hzaVar.c;
        if (r27Var == null) {
            r27Var = r27.d((Context) hzaVar.b);
            hzaVar.c = r27Var;
        }
        r27Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = o6e.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                j27 j27Var = new j27(bundle, arrayList);
                if (((gqd) this.c.get(str)) == null) {
                    this.c.put(str, new gqd(j27Var));
                }
                el6 el6Var = f;
                String a2 = o6e.a(str);
                el6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                hza hzaVar2 = this.e;
                r27 r27Var2 = (r27) hzaVar2.c;
                if (r27Var2 == null) {
                    r27Var2 = r27.d((Context) hzaVar2.b);
                    hzaVar2.c = r27Var2;
                }
                r27Var2.a(j27Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(p27 p27Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        el6 el6Var = f;
        el6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), p27Var);
        synchronized (this.c) {
            el6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                gqd gqdVar = (gqd) entry.getValue();
                if (p27Var.h(gqdVar.b)) {
                    el6 el6Var2 = f;
                    if (z) {
                        el6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = gqdVar.a.add(p27Var);
                        if (!remove) {
                            Log.w(el6Var2.a, el6Var2.d("Route " + String.valueOf(p27Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        el6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = gqdVar.a.remove(p27Var);
                        if (!remove) {
                            Log.w(el6Var2.a, el6Var2.d("Route " + String.valueOf(p27Var) + " already removed from appId " + str, new Object[0]));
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
                        gqd gqdVar2 = (gqd) this.c.get(qhf.a(str2));
                        if (gqdVar2 == null) {
                            int i = lke.r;
                            z3 = ane.G;
                        } else {
                            LinkedHashSet linkedHashSet = gqdVar2.a;
                            int i2 = lke.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = lke.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                cnd.b(hashMap.entrySet());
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
