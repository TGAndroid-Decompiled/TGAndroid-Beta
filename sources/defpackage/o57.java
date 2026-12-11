package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class o57 {
    public final zn8 a;
    public final sc3 b;
    public final k94 f;
    public final lc3 i;
    public final gpb j;
    public boolean l;
    public nsa k = new nsa();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public o57(k94 k94Var, lc3 lc3Var, gpb gpbVar, zn8 zn8Var, sc3 sc3Var) {
        this.a = zn8Var;
        this.b = sc3Var;
        this.f = k94Var;
        this.i = lc3Var;
        this.j = gpbVar;
    }

    public final j0c a(int i, ArrayList arrayList, nsa nsaVar) {
        if (!arrayList.isEmpty()) {
            this.k = nsaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                n57 n57Var = (n57) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    n57 n57Var2 = (n57) arrayList2.get(i2 - 1);
                    n57Var.d = n57Var2.a.o.e.o() + n57Var2.d;
                    n57Var.e = false;
                    n57Var.c.clear();
                } else {
                    n57Var.d = 0;
                    n57Var.e = false;
                    n57Var.c.clear();
                }
                int o = n57Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((n57) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, n57Var);
                this.e.put(n57Var.b, n57Var);
                if (this.l) {
                    e(n57Var);
                    if (this.d.isEmpty()) {
                        this.h.add(n57Var);
                    } else {
                        m57 m57Var = (m57) this.g.get(n57Var);
                        if (m57Var != null) {
                            m57Var.a.d(m57Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final j0c b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return j0c.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            n57 n57Var = (n57) arrayList.get(i2);
            n57Var.d = i;
            i += n57Var.a.o.e.o();
        }
        return new io8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            n57 n57Var = (n57) it.next();
            if (n57Var.c.isEmpty()) {
                m57 m57Var = (m57) this.g.get(n57Var);
                if (m57Var != null) {
                    m57Var.a.d(m57Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(n57 n57Var) {
        if (n57Var.e && n57Var.c.isEmpty()) {
            m57 m57Var = (m57) this.g.remove(n57Var);
            m57Var.getClass();
            l57 l57Var = m57Var.c;
            bi0 bi0Var = m57Var.a;
            bi0Var.p(m57Var.b);
            bi0Var.s(l57Var);
            bi0Var.r(l57Var);
            this.h.remove(n57Var);
        }
    }

    public final void e(n57 n57Var) {
        ir6 ir6Var = n57Var.a;
        ?? r1 = new c57() {
            @Override
            public final void a(bi0 bi0Var, j0c j0cVar) {
                gpb gpbVar = o57.this.f.h;
                gpbVar.g(2);
                gpbVar.h(22);
            }
        };
        l57 l57Var = new l57(this, n57Var);
        this.g.put(n57Var, new m57(ir6Var, r1, l57Var));
        Handler handler = new Handler(nkc.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = l57Var;
        ((CopyOnWriteArrayList) ir6Var.c.d).add(obj);
        Handler handler2 = new Handler(nkc.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = ir6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = l57Var;
        copyOnWriteArrayList.add(obj2);
        ir6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            n57 n57Var = (n57) arrayList.remove(i3);
            this.e.remove(n57Var.b);
            int i4 = -n57Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((n57) arrayList.get(i5)).d += i4;
            }
            n57Var.e = true;
            if (this.l) {
                d(n57Var);
            }
        }
    }
}
