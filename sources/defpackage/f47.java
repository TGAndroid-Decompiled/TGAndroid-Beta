package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class f47 {
    public final ol8 a;
    public final kc3 b;
    public final d94 f;
    public final dc3 i;
    public final tmb j;
    public boolean l;
    public gqa k = new gqa();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public f47(d94 d94Var, dc3 dc3Var, tmb tmbVar, ol8 ol8Var, kc3 kc3Var) {
        this.a = ol8Var;
        this.b = kc3Var;
        this.f = d94Var;
        this.i = dc3Var;
        this.j = tmbVar;
    }

    public final xxb a(int i, ArrayList arrayList, gqa gqaVar) {
        if (!arrayList.isEmpty()) {
            this.k = gqaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                e47 e47Var = (e47) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    e47 e47Var2 = (e47) arrayList2.get(i2 - 1);
                    e47Var.d = e47Var2.a.o.e.o() + e47Var2.d;
                    e47Var.e = false;
                    e47Var.c.clear();
                } else {
                    e47Var.d = 0;
                    e47Var.e = false;
                    e47Var.c.clear();
                }
                int o = e47Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((e47) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, e47Var);
                this.e.put(e47Var.b, e47Var);
                if (this.l) {
                    e(e47Var);
                    if (this.d.isEmpty()) {
                        this.h.add(e47Var);
                    } else {
                        d47 d47Var = (d47) this.g.get(e47Var);
                        if (d47Var != null) {
                            d47Var.a.d(d47Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final xxb b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return xxb.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            e47 e47Var = (e47) arrayList.get(i2);
            e47Var.d = i;
            i += e47Var.a.o.e.o();
        }
        return new xl8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            e47 e47Var = (e47) it.next();
            if (e47Var.c.isEmpty()) {
                d47 d47Var = (d47) this.g.get(e47Var);
                if (d47Var != null) {
                    d47Var.a.d(d47Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(e47 e47Var) {
        if (e47Var.e && e47Var.c.isEmpty()) {
            d47 d47Var = (d47) this.g.remove(e47Var);
            d47Var.getClass();
            c47 c47Var = d47Var.c;
            ph0 ph0Var = d47Var.a;
            ph0Var.p(d47Var.b);
            ph0Var.s(c47Var);
            ph0Var.r(c47Var);
            this.h.remove(e47Var);
        }
    }

    public final void e(e47 e47Var) {
        lp6 lp6Var = e47Var.a;
        ?? r1 = new t37() {
            @Override
            public final void a(ph0 ph0Var, xxb xxbVar) {
                tmb tmbVar = f47.this.f.h;
                tmbVar.g(2);
                tmbVar.h(22);
            }
        };
        c47 c47Var = new c47(this, e47Var);
        this.g.put(e47Var, new d47(lp6Var, r1, c47Var));
        Handler handler = new Handler(hic.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = c47Var;
        ((CopyOnWriteArrayList) lp6Var.c.d).add(obj);
        Handler handler2 = new Handler(hic.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = lp6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = c47Var;
        copyOnWriteArrayList.add(obj2);
        lp6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            e47 e47Var = (e47) arrayList.remove(i3);
            this.e.remove(e47Var.b);
            int i4 = -e47Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((e47) arrayList.get(i5)).d += i4;
            }
            e47Var.e = true;
            if (this.l) {
                d(e47Var);
            }
        }
    }
}
