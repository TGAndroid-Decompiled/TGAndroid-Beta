package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class f27 {
    public final ti8 a;
    public final tb3 b;
    public final f84 f;
    public final mb3 i;
    public final xjb j;
    public boolean l;
    public kna k = new kna();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public f27(f84 f84Var, mb3 mb3Var, xjb xjbVar, ti8 ti8Var, tb3 tb3Var) {
        this.a = ti8Var;
        this.b = tb3Var;
        this.f = f84Var;
        this.i = mb3Var;
        this.j = xjbVar;
    }

    public final cvb a(int i, ArrayList arrayList, kna knaVar) {
        if (!arrayList.isEmpty()) {
            this.k = knaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                e27 e27Var = (e27) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    e27 e27Var2 = (e27) arrayList2.get(i2 - 1);
                    e27Var.d = e27Var2.a.o.e.o() + e27Var2.d;
                    e27Var.e = false;
                    e27Var.c.clear();
                } else {
                    e27Var.d = 0;
                    e27Var.e = false;
                    e27Var.c.clear();
                }
                int o = e27Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((e27) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, e27Var);
                this.e.put(e27Var.b, e27Var);
                if (this.l) {
                    e(e27Var);
                    if (this.d.isEmpty()) {
                        this.h.add(e27Var);
                    } else {
                        d27 d27Var = (d27) this.g.get(e27Var);
                        if (d27Var != null) {
                            d27Var.a.d(d27Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final cvb b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return cvb.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            e27 e27Var = (e27) arrayList.get(i2);
            e27Var.d = i;
            i += e27Var.a.o.e.o();
        }
        return new dj8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            e27 e27Var = (e27) it.next();
            if (e27Var.c.isEmpty()) {
                d27 d27Var = (d27) this.g.get(e27Var);
                if (d27Var != null) {
                    d27Var.a.d(d27Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(e27 e27Var) {
        if (e27Var.e && e27Var.c.isEmpty()) {
            d27 d27Var = (d27) this.g.remove(e27Var);
            d27Var.getClass();
            c27 c27Var = d27Var.c;
            sh0 sh0Var = d27Var.a;
            sh0Var.p(d27Var.b);
            sh0Var.s(c27Var);
            sh0Var.r(c27Var);
            this.h.remove(e27Var);
        }
    }

    public final void e(e27 e27Var) {
        ln6 ln6Var = e27Var.a;
        ?? r1 = new t17() {
            @Override
            public final void a(sh0 sh0Var, cvb cvbVar) {
                xjb xjbVar = f27.this.f.h;
                xjbVar.g(2);
                xjbVar.h(22);
            }
        };
        c27 c27Var = new c27(this, e27Var);
        this.g.put(e27Var, new d27(ln6Var, r1, c27Var));
        Handler handler = new Handler(ifc.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = c27Var;
        ((CopyOnWriteArrayList) ln6Var.c.d).add(obj);
        Handler handler2 = new Handler(ifc.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = ln6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = c27Var;
        copyOnWriteArrayList.add(obj2);
        ln6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            e27 e27Var = (e27) arrayList.remove(i3);
            this.e.remove(e27Var.b);
            int i4 = -e27Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((e27) arrayList.get(i5)).d += i4;
            }
            e27Var.e = true;
            if (this.l) {
                d(e27Var);
            }
        }
    }
}
