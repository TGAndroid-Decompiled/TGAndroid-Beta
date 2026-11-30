package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class m17 {
    public final ki8 a;
    public final ua3 b;
    public final l74 f;
    public final na3 i;
    public final njb j;
    public boolean l;
    public bna k = new bna();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public m17(l74 l74Var, na3 na3Var, njb njbVar, ki8 ki8Var, ua3 ua3Var) {
        this.a = ki8Var;
        this.b = ua3Var;
        this.f = l74Var;
        this.i = na3Var;
        this.j = njbVar;
    }

    public final qub a(int i, ArrayList arrayList, bna bnaVar) {
        if (!arrayList.isEmpty()) {
            this.k = bnaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                l17 l17Var = (l17) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    l17 l17Var2 = (l17) arrayList2.get(i2 - 1);
                    l17Var.d = l17Var2.a.o.e.o() + l17Var2.d;
                    l17Var.e = false;
                    l17Var.c.clear();
                } else {
                    l17Var.d = 0;
                    l17Var.e = false;
                    l17Var.c.clear();
                }
                int o = l17Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((l17) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, l17Var);
                this.e.put(l17Var.b, l17Var);
                if (this.l) {
                    e(l17Var);
                    if (this.d.isEmpty()) {
                        this.h.add(l17Var);
                    } else {
                        k17 k17Var = (k17) this.g.get(l17Var);
                        if (k17Var != null) {
                            k17Var.a.d(k17Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final qub b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return qub.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            l17 l17Var = (l17) arrayList.get(i2);
            l17Var.d = i;
            i += l17Var.a.o.e.o();
        }
        return new ti8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            l17 l17Var = (l17) it.next();
            if (l17Var.c.isEmpty()) {
                k17 k17Var = (k17) this.g.get(l17Var);
                if (k17Var != null) {
                    k17Var.a.d(k17Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(l17 l17Var) {
        if (l17Var.e && l17Var.c.isEmpty()) {
            k17 k17Var = (k17) this.g.remove(l17Var);
            k17Var.getClass();
            j17 j17Var = k17Var.c;
            rg0 rg0Var = k17Var.a;
            rg0Var.p(k17Var.b);
            rg0Var.s(j17Var);
            rg0Var.r(j17Var);
            this.h.remove(l17Var);
        }
    }

    public final void e(l17 l17Var) {
        rm6 rm6Var = l17Var.a;
        ?? r1 = new a17() {
            @Override
            public final void a(rg0 rg0Var, qub qubVar) {
                njb njbVar = m17.this.f.h;
                njbVar.g(2);
                njbVar.h(22);
            }
        };
        j17 j17Var = new j17(this, l17Var);
        this.g.put(l17Var, new k17(rm6Var, r1, j17Var));
        Handler handler = new Handler(xec.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = j17Var;
        ((CopyOnWriteArrayList) rm6Var.c.d).add(obj);
        Handler handler2 = new Handler(xec.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = rm6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = j17Var;
        copyOnWriteArrayList.add(obj2);
        rm6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            l17 l17Var = (l17) arrayList.remove(i3);
            this.e.remove(l17Var.b);
            int i4 = -l17Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((l17) arrayList.get(i5)).d += i4;
            }
            l17Var.e = true;
            if (this.l) {
                d(l17Var);
            }
        }
    }
}
