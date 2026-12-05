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
public final class snd extends m07 {
    public static final ui6 f = new ui6("MRDiscoveryCallback", null);
    public final wqb e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final pnd a = new pnd(this);

    public snd(Context context) {
        this.e = new wqb(context, (byte) 13);
    }

    @Override
    public final void d(r07 r07Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(r07Var, true);
    }

    @Override
    public final void e(r07 r07Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(r07Var, true);
    }

    @Override
    public final void f(r07 r07Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(r07Var, false);
    }

    public final void m() {
        ui6 ui6Var = f;
        ui6Var.b(tg4.o(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        ui6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new qf9(Looper.getMainLooper(), (byte) 3).post(new wmd(this, (byte) 1));
        }
    }

    public final void n() {
        wqb wqbVar = this.e;
        t07 t07Var = (t07) wqbVar.c;
        if (t07Var == null) {
            t07Var = t07.d((Context) wqbVar.b);
            wqbVar.c = t07Var;
        }
        t07Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = r3e.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                l07 l07Var = new l07(bundle, arrayList);
                if (((jnd) this.c.get(str)) == null) {
                    this.c.put(str, new jnd(l07Var));
                }
                ui6 ui6Var = f;
                String a2 = r3e.a(str);
                ui6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                wqb wqbVar2 = this.e;
                t07 t07Var2 = (t07) wqbVar2.c;
                if (t07Var2 == null) {
                    t07Var2 = t07.d((Context) wqbVar2.b);
                    wqbVar2.c = t07Var2;
                }
                t07Var2.a(l07Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(r07 r07Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        ui6 ui6Var = f;
        ui6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), r07Var);
        synchronized (this.c) {
            ui6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                jnd jndVar = (jnd) entry.getValue();
                if (r07Var.h(jndVar.b)) {
                    ui6 ui6Var2 = f;
                    if (z) {
                        ui6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = jndVar.a.add(r07Var);
                        if (!remove) {
                            Log.w(ui6Var2.a, ui6Var2.d("Route " + String.valueOf(r07Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        ui6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = jndVar.a.remove(r07Var);
                        if (!remove) {
                            Log.w(ui6Var2.a, ui6Var2.d("Route " + String.valueOf(r07Var) + " already removed from appId " + str, new Object[0]));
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
                        jnd jndVar2 = (jnd) this.c.get(ref.a(str2));
                        if (jndVar2 == null) {
                            int i = ohe.r;
                            z3 = cke.G;
                        } else {
                            LinkedHashSet linkedHashSet = jndVar2.a;
                            int i2 = ohe.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = ohe.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                ekd.b(hashMap.entrySet());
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
