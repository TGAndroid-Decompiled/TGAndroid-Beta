package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class l37 {
    public final uk8 a;
    public final rb3 b;
    public final i84 f;
    public final kb3 i;
    public final wlb j;
    public boolean l;
    public mpa k = new mpa();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public l37(i84 i84Var, kb3 kb3Var, wlb wlbVar, uk8 uk8Var, rb3 rb3Var) {
        this.a = uk8Var;
        this.b = rb3Var;
        this.f = i84Var;
        this.i = kb3Var;
        this.j = wlbVar;
    }

    public final zwb a(int i, ArrayList arrayList, mpa mpaVar) {
        if (!arrayList.isEmpty()) {
            this.k = mpaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                k37 k37Var = (k37) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    k37 k37Var2 = (k37) arrayList2.get(i2 - 1);
                    k37Var.d = k37Var2.a.o.e.o() + k37Var2.d;
                    k37Var.e = false;
                    k37Var.c.clear();
                } else {
                    k37Var.d = 0;
                    k37Var.e = false;
                    k37Var.c.clear();
                }
                int o = k37Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((k37) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, k37Var);
                this.e.put(k37Var.b, k37Var);
                if (this.l) {
                    e(k37Var);
                    if (this.d.isEmpty()) {
                        this.h.add(k37Var);
                    } else {
                        j37 j37Var = (j37) this.g.get(k37Var);
                        if (j37Var != null) {
                            j37Var.a.d(j37Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final zwb b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return zwb.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            k37 k37Var = (k37) arrayList.get(i2);
            k37Var.d = i;
            i += k37Var.a.o.e.o();
        }
        return new dl8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            k37 k37Var = (k37) it.next();
            if (k37Var.c.isEmpty()) {
                j37 j37Var = (j37) this.g.get(k37Var);
                if (j37Var != null) {
                    j37Var.a.d(j37Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(k37 k37Var) {
        if (k37Var.e && k37Var.c.isEmpty()) {
            j37 j37Var = (j37) this.g.remove(k37Var);
            j37Var.getClass();
            i37 i37Var = j37Var.c;
            ch0 ch0Var = j37Var.a;
            ch0Var.p(j37Var.b);
            ch0Var.s(i37Var);
            ch0Var.r(i37Var);
            this.h.remove(k37Var);
        }
    }

    public final void e(k37 k37Var) {
        ro6 ro6Var = k37Var.a;
        ?? r1 = new z27() {
            @Override
            public final void a(ch0 ch0Var, zwb zwbVar) {
                wlb wlbVar = l37.this.f.h;
                wlbVar.g(2);
                wlbVar.h(22);
            }
        };
        i37 i37Var = new i37(this, k37Var);
        this.g.put(k37Var, new j37(ro6Var, r1, i37Var));
        Handler handler = new Handler(ghc.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = i37Var;
        ((CopyOnWriteArrayList) ro6Var.c.d).add(obj);
        Handler handler2 = new Handler(ghc.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = ro6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = i37Var;
        copyOnWriteArrayList.add(obj2);
        ro6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            k37 k37Var = (k37) arrayList.remove(i3);
            this.e.remove(k37Var.b);
            int i4 = -k37Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((k37) arrayList.get(i5)).d += i4;
            }
            k37Var.e = true;
            if (this.l) {
                d(k37Var);
            }
        }
    }
}
