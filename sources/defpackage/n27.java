package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class n27 {
    public final sj8 a;
    public final xa3 b;
    public final n74 f;
    public final qa3 i;
    public final ukb j;
    public boolean l;
    public ioa k = new ioa();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public n27(n74 n74Var, qa3 qa3Var, ukb ukbVar, sj8 sj8Var, xa3 xa3Var) {
        this.a = sj8Var;
        this.b = xa3Var;
        this.f = n74Var;
        this.i = qa3Var;
        this.j = ukbVar;
    }

    public final xvb a(int i, ArrayList arrayList, ioa ioaVar) {
        if (!arrayList.isEmpty()) {
            this.k = ioaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                m27 m27Var = (m27) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    m27 m27Var2 = (m27) arrayList2.get(i2 - 1);
                    m27Var.d = m27Var2.a.o.e.o() + m27Var2.d;
                    m27Var.e = false;
                    m27Var.c.clear();
                } else {
                    m27Var.d = 0;
                    m27Var.e = false;
                    m27Var.c.clear();
                }
                int o = m27Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((m27) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, m27Var);
                this.e.put(m27Var.b, m27Var);
                if (this.l) {
                    e(m27Var);
                    if (this.d.isEmpty()) {
                        this.h.add(m27Var);
                    } else {
                        l27 l27Var = (l27) this.g.get(m27Var);
                        if (l27Var != null) {
                            l27Var.a.d(l27Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final xvb b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return xvb.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            m27 m27Var = (m27) arrayList.get(i2);
            m27Var.d = i;
            i += m27Var.a.o.e.o();
        }
        return new bk8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            m27 m27Var = (m27) it.next();
            if (m27Var.c.isEmpty()) {
                l27 l27Var = (l27) this.g.get(m27Var);
                if (l27Var != null) {
                    l27Var.a.d(l27Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(m27 m27Var) {
        if (m27Var.e && m27Var.c.isEmpty()) {
            l27 l27Var = (l27) this.g.remove(m27Var);
            l27Var.getClass();
            k27 k27Var = l27Var.c;
            rg0 rg0Var = l27Var.a;
            rg0Var.p(l27Var.b);
            rg0Var.s(k27Var);
            rg0Var.r(k27Var);
            this.h.remove(m27Var);
        }
    }

    public final void e(m27 m27Var) {
        un6 un6Var = m27Var.a;
        ?? r1 = new b27() {
            @Override
            public final void a(rg0 rg0Var, xvb xvbVar) {
                ukb ukbVar = n27.this.f.h;
                ukbVar.g(2);
                ukbVar.h(22);
            }
        };
        k27 k27Var = new k27(this, m27Var);
        this.g.put(m27Var, new l27(un6Var, r1, k27Var));
        Handler handler = new Handler(egc.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = k27Var;
        ((CopyOnWriteArrayList) un6Var.c.d).add(obj);
        Handler handler2 = new Handler(egc.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = un6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = k27Var;
        copyOnWriteArrayList.add(obj2);
        un6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            m27 m27Var = (m27) arrayList.remove(i3);
            this.e.remove(m27Var.b);
            int i4 = -m27Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((m27) arrayList.get(i5)).d += i4;
            }
            m27Var.e = true;
            if (this.l) {
                d(m27Var);
            }
        }
    }
}
