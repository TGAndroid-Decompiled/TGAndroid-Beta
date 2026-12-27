package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class gdf implements Runnable {
    public final jdf a;
    public final byte b;
    public final jdf c;
    public final Object d;

    public gdf(jdf jdfVar, Object obj, byte b) {
        this.b = b;
        this.c = jdfVar;
        this.a = jdfVar;
        this.d = obj;
    }

    public final void a() {
        l3b l3bVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        jdf jdfVar = this.c;
        switch (b) {
            case 0:
                xb5 xb5Var = jdfVar.d;
                kdf kdfVar = jdfVar.a.e;
                Context context = jdfVar.c;
                l8b l8bVar = new l8b(xb5Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (sb5 sb5Var : hashMap.keySet()) {
                    if (sb5Var.v() && !((edf) hashMap.get(sb5Var)).c) {
                        arrayList.add(sb5Var);
                    } else {
                        arrayList2.add(sb5Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = l8bVar.F(context, (sb5) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = l8bVar.F(context, (sb5) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    kdfVar.sendMessage(kdfVar.obtainMessage(1, new fdf(this, jdfVar, new nx2(i2, null, null))));
                    return;
                }
                if (jdfVar.y && (l3bVar = jdfVar.w) != null) {
                    l3bVar.a(new zi0(l3bVar));
                }
                for (sb5 sb5Var2 : hashMap.keySet()) {
                    yi0 yi0Var = (yi0) hashMap.get(sb5Var2);
                    if (sb5Var2.v() && l8bVar.F(context, sb5Var2) != 0) {
                        kdfVar.sendMessage(kdfVar.obtainMessage(1, new cdf(this, jdfVar, yi0Var)));
                    } else {
                        sb5Var2.a(yi0Var);
                    }
                }
                return;
            default:
                rdf rdfVar = jdfVar.a;
                mdf mdfVar = rdfVar.o;
                tl4 tl4Var = jdfVar.L;
                if (tl4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) tl4Var.b);
                    Map map = (Map) tl4Var.d;
                    for (zp zpVar : map.keySet()) {
                        if (!rdfVar.i.containsKey(zpVar.b)) {
                            map.get(zpVar).getClass();
                            zwd.f();
                            return;
                        }
                    }
                    set = hashSet;
                }
                mdfVar.J = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((sb5) arrayList3.get(i)).j(jdfVar.I, rdfVar.o.J);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        jdf jdfVar = this.a;
        ReentrantLock reentrantLock = jdfVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                kdf kdfVar = jdfVar.a.e;
                kdfVar.sendMessage(kdfVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
