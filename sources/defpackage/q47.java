package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class q47 {
    public final vm8 a;
    public final kc3 b;
    public final d94 f;
    public final dc3 i;
    public final gob j;
    public boolean l;
    public mra k = new mra();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public q47(d94 d94Var, dc3 dc3Var, gob gobVar, vm8 vm8Var, kc3 kc3Var) {
        this.a = vm8Var;
        this.b = kc3Var;
        this.f = d94Var;
        this.i = dc3Var;
        this.j = gobVar;
    }

    public final nzb a(int i, ArrayList arrayList, mra mraVar) {
        if (!arrayList.isEmpty()) {
            this.k = mraVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                p47 p47Var = (p47) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    p47 p47Var2 = (p47) arrayList2.get(i2 - 1);
                    p47Var.d = p47Var2.a.o.e.o() + p47Var2.d;
                    p47Var.e = false;
                    p47Var.c.clear();
                } else {
                    p47Var.d = 0;
                    p47Var.e = false;
                    p47Var.c.clear();
                }
                int o = p47Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((p47) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, p47Var);
                this.e.put(p47Var.b, p47Var);
                if (this.l) {
                    e(p47Var);
                    if (this.d.isEmpty()) {
                        this.h.add(p47Var);
                    } else {
                        o47 o47Var = (o47) this.g.get(p47Var);
                        if (o47Var != null) {
                            o47Var.a.d(o47Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final nzb b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return nzb.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            p47 p47Var = (p47) arrayList.get(i2);
            p47Var.d = i;
            i += p47Var.a.o.e.o();
        }
        return new en8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            p47 p47Var = (p47) it.next();
            if (p47Var.c.isEmpty()) {
                o47 o47Var = (o47) this.g.get(p47Var);
                if (o47Var != null) {
                    o47Var.a.d(o47Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(p47 p47Var) {
        if (p47Var.e && p47Var.c.isEmpty()) {
            o47 o47Var = (o47) this.g.remove(p47Var);
            o47Var.getClass();
            n47 n47Var = o47Var.c;
            qh0 qh0Var = o47Var.a;
            qh0Var.p(o47Var.b);
            qh0Var.s(n47Var);
            qh0Var.r(n47Var);
            this.h.remove(p47Var);
        }
    }

    public final void e(p47 p47Var) {
        wp6 wp6Var = p47Var.a;
        ?? r1 = new e47() {
            @Override
            public final void a(qh0 qh0Var, nzb nzbVar) {
                gob gobVar = q47.this.f.h;
                gobVar.g(2);
                gobVar.h(22);
            }
        };
        n47 n47Var = new n47(this, p47Var);
        this.g.put(p47Var, new o47(wp6Var, r1, n47Var));
        Handler handler = new Handler(wjc.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = n47Var;
        ((CopyOnWriteArrayList) wp6Var.c.d).add(obj);
        Handler handler2 = new Handler(wjc.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = wp6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = n47Var;
        copyOnWriteArrayList.add(obj2);
        wp6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            p47 p47Var = (p47) arrayList.remove(i3);
            this.e.remove(p47Var.b);
            int i4 = -p47Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((p47) arrayList.get(i5)).d += i4;
            }
            p47Var.e = true;
            if (this.l) {
                d(p47Var);
            }
        }
    }
}
