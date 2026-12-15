package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class p67 {
    public final fp8 a;
    public final gd3 b;
    public final ba4 f;
    public final zc3 i;
    public final erb j;
    public boolean l;
    public cua k = new cua();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public p67(ba4 ba4Var, zc3 zc3Var, erb erbVar, fp8 fp8Var, gd3 gd3Var) {
        this.a = fp8Var;
        this.b = gd3Var;
        this.f = ba4Var;
        this.i = zc3Var;
        this.j = erbVar;
    }

    public final l2c a(int i, ArrayList arrayList, cua cuaVar) {
        if (!arrayList.isEmpty()) {
            this.k = cuaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                o67 o67Var = (o67) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    o67 o67Var2 = (o67) arrayList2.get(i2 - 1);
                    o67Var.d = o67Var2.a.o.e.o() + o67Var2.d;
                    o67Var.e = false;
                    o67Var.c.clear();
                } else {
                    o67Var.d = 0;
                    o67Var.e = false;
                    o67Var.c.clear();
                }
                int o = o67Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((o67) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, o67Var);
                this.e.put(o67Var.b, o67Var);
                if (this.l) {
                    e(o67Var);
                    if (this.d.isEmpty()) {
                        this.h.add(o67Var);
                    } else {
                        n67 n67Var = (n67) this.g.get(o67Var);
                        if (n67Var != null) {
                            n67Var.a.d(n67Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final l2c b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return l2c.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            o67 o67Var = (o67) arrayList.get(i2);
            o67Var.d = i;
            i += o67Var.a.o.e.o();
        }
        return new op8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            o67 o67Var = (o67) it.next();
            if (o67Var.c.isEmpty()) {
                n67 n67Var = (n67) this.g.get(o67Var);
                if (n67Var != null) {
                    n67Var.a.d(n67Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(o67 o67Var) {
        if (o67Var.e && o67Var.c.isEmpty()) {
            n67 n67Var = (n67) this.g.remove(o67Var);
            n67Var.getClass();
            m67 m67Var = n67Var.c;
            bi0 bi0Var = n67Var.a;
            bi0Var.p(n67Var.b);
            bi0Var.s(m67Var);
            bi0Var.r(m67Var);
            this.h.remove(o67Var);
        }
    }

    public final void e(o67 o67Var) {
        hs6 hs6Var = o67Var.a;
        ?? r1 = new d67() {
            @Override
            public final void a(bi0 bi0Var, l2c l2cVar) {
                erb erbVar = p67.this.f.h;
                erbVar.g(2);
                erbVar.h(22);
            }
        };
        m67 m67Var = new m67(this, o67Var);
        this.g.put(o67Var, new n67(hs6Var, r1, m67Var));
        Handler handler = new Handler(smc.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = m67Var;
        ((CopyOnWriteArrayList) hs6Var.c.d).add(obj);
        Handler handler2 = new Handler(smc.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = hs6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = m67Var;
        copyOnWriteArrayList.add(obj2);
        hs6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            o67 o67Var = (o67) arrayList.remove(i3);
            this.e.remove(o67Var.b);
            int i4 = -o67Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((o67) arrayList.get(i5)).d += i4;
            }
            o67Var.e = true;
            if (this.l) {
                d(o67Var);
            }
        }
    }
}
