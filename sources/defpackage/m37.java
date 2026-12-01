package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class m37 {
    public final wk8 a;
    public final rb3 b;
    public final j84 f;
    public final kb3 i;
    public final zlb j;
    public boolean l;
    public ppa k = new ppa();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public m37(j84 j84Var, kb3 kb3Var, zlb zlbVar, wk8 wk8Var, rb3 rb3Var) {
        this.a = wk8Var;
        this.b = rb3Var;
        this.f = j84Var;
        this.i = kb3Var;
        this.j = zlbVar;
    }

    public final cxb a(int i, ArrayList arrayList, ppa ppaVar) {
        if (!arrayList.isEmpty()) {
            this.k = ppaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                l37 l37Var = (l37) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    l37 l37Var2 = (l37) arrayList2.get(i2 - 1);
                    l37Var.d = l37Var2.a.o.e.o() + l37Var2.d;
                    l37Var.e = false;
                    l37Var.c.clear();
                } else {
                    l37Var.d = 0;
                    l37Var.e = false;
                    l37Var.c.clear();
                }
                int o = l37Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((l37) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, l37Var);
                this.e.put(l37Var.b, l37Var);
                if (this.l) {
                    e(l37Var);
                    if (this.d.isEmpty()) {
                        this.h.add(l37Var);
                    } else {
                        k37 k37Var = (k37) this.g.get(l37Var);
                        if (k37Var != null) {
                            k37Var.a.d(k37Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final cxb b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return cxb.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            l37 l37Var = (l37) arrayList.get(i2);
            l37Var.d = i;
            i += l37Var.a.o.e.o();
        }
        return new gl8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            l37 l37Var = (l37) it.next();
            if (l37Var.c.isEmpty()) {
                k37 k37Var = (k37) this.g.get(l37Var);
                if (k37Var != null) {
                    k37Var.a.d(k37Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(l37 l37Var) {
        if (l37Var.e && l37Var.c.isEmpty()) {
            k37 k37Var = (k37) this.g.remove(l37Var);
            k37Var.getClass();
            j37 j37Var = k37Var.c;
            ch0 ch0Var = k37Var.a;
            ch0Var.p(k37Var.b);
            ch0Var.s(j37Var);
            ch0Var.r(j37Var);
            this.h.remove(l37Var);
        }
    }

    public final void e(l37 l37Var) {
        so6 so6Var = l37Var.a;
        ?? r1 = new a37() {
            @Override
            public final void a(ch0 ch0Var, cxb cxbVar) {
                zlb zlbVar = m37.this.f.h;
                zlbVar.g(2);
                zlbVar.h(22);
            }
        };
        j37 j37Var = new j37(this, l37Var);
        this.g.put(l37Var, new k37(so6Var, r1, j37Var));
        Handler handler = new Handler(jhc.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = j37Var;
        ((CopyOnWriteArrayList) so6Var.c.d).add(obj);
        Handler handler2 = new Handler(jhc.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = so6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = j37Var;
        copyOnWriteArrayList.add(obj2);
        so6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            l37 l37Var = (l37) arrayList.remove(i3);
            this.e.remove(l37Var.b);
            int i4 = -l37Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((l37) arrayList.get(i5)).d += i4;
            }
            l37Var.e = true;
            if (this.l) {
                d(l37Var);
            }
        }
    }
}
