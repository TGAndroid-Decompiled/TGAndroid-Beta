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
public final class dmd extends b07 {
    public static final ji6 f = new ji6("MRDiscoveryCallback", null);
    public final jpb e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final amd a = new amd(this);

    public dmd(Context context) {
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
        ji6 ji6Var = f;
        ji6Var.b(jg4.n(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        ji6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new le9(Looper.getMainLooper(), (byte) 3).post(new hld(this, (byte) 1));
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
                String a = c2e.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                a07 a07Var = new a07(bundle, arrayList);
                if (((uld) this.c.get(str)) == null) {
                    this.c.put(str, new uld(a07Var));
                }
                ji6 ji6Var = f;
                String a2 = c2e.a(str);
                ji6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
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
        ji6 ji6Var = f;
        ji6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), g07Var);
        synchronized (this.c) {
            ji6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                uld uldVar = (uld) entry.getValue();
                if (g07Var.h(uldVar.b)) {
                    ji6 ji6Var2 = f;
                    if (z) {
                        ji6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = uldVar.a.add(g07Var);
                        if (!remove) {
                            Log.w(ji6Var2.a, ji6Var2.d("Route " + String.valueOf(g07Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        ji6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = uldVar.a.remove(g07Var);
                        if (!remove) {
                            Log.w(ji6Var2.a, ji6Var2.d("Route " + String.valueOf(g07Var) + " already removed from appId " + str, new Object[0]));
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
                        uld uldVar2 = (uld) this.c.get(adf.a(str2));
                        if (uldVar2 == null) {
                            int i = zfe.r;
                            z3 = oie.G;
                        } else {
                            LinkedHashSet linkedHashSet = uldVar2.a;
                            int i2 = zfe.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = zfe.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                qid.b(hashMap.entrySet());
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
