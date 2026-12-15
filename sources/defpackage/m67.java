package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class m67 {
    public final cp8 a;
    public final gd3 b;
    public final aa4 f;
    public final zc3 i;
    public final yqb j;
    public boolean l;
    public zta k = new zta();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public m67(aa4 aa4Var, zc3 zc3Var, yqb yqbVar, cp8 cp8Var, gd3 gd3Var) {
        this.a = cp8Var;
        this.b = gd3Var;
        this.f = aa4Var;
        this.i = zc3Var;
        this.j = yqbVar;
    }

    public final h2c a(int i, ArrayList arrayList, zta ztaVar) {
        if (!arrayList.isEmpty()) {
            this.k = ztaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                l67 l67Var = (l67) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    l67 l67Var2 = (l67) arrayList2.get(i2 - 1);
                    l67Var.d = l67Var2.a.o.e.o() + l67Var2.d;
                    l67Var.e = false;
                    l67Var.c.clear();
                } else {
                    l67Var.d = 0;
                    l67Var.e = false;
                    l67Var.c.clear();
                }
                int o = l67Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((l67) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, l67Var);
                this.e.put(l67Var.b, l67Var);
                if (this.l) {
                    e(l67Var);
                    if (this.d.isEmpty()) {
                        this.h.add(l67Var);
                    } else {
                        k67 k67Var = (k67) this.g.get(l67Var);
                        if (k67Var != null) {
                            k67Var.a.d(k67Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final h2c b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return h2c.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            l67 l67Var = (l67) arrayList.get(i2);
            l67Var.d = i;
            i += l67Var.a.o.e.o();
        }
        return new lp8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            l67 l67Var = (l67) it.next();
            if (l67Var.c.isEmpty()) {
                k67 k67Var = (k67) this.g.get(l67Var);
                if (k67Var != null) {
                    k67Var.a.d(k67Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(l67 l67Var) {
        if (l67Var.e && l67Var.c.isEmpty()) {
            k67 k67Var = (k67) this.g.remove(l67Var);
            k67Var.getClass();
            j67 j67Var = k67Var.c;
            bi0 bi0Var = k67Var.a;
            bi0Var.p(k67Var.b);
            bi0Var.s(j67Var);
            bi0Var.r(j67Var);
            this.h.remove(l67Var);
        }
    }

    public final void e(l67 l67Var) {
        es6 es6Var = l67Var.a;
        ?? r1 = new a67() {
            @Override
            public final void a(bi0 bi0Var, h2c h2cVar) {
                yqb yqbVar = m67.this.f.h;
                yqbVar.g(2);
                yqbVar.h(22);
            }
        };
        j67 j67Var = new j67(this, l67Var);
        this.g.put(l67Var, new k67(es6Var, r1, j67Var));
        Handler handler = new Handler(nmc.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = j67Var;
        ((CopyOnWriteArrayList) es6Var.c.d).add(obj);
        Handler handler2 = new Handler(nmc.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = es6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = j67Var;
        copyOnWriteArrayList.add(obj2);
        es6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            l67 l67Var = (l67) arrayList.remove(i3);
            this.e.remove(l67Var.b);
            int i4 = -l67Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((l67) arrayList.get(i5)).d += i4;
            }
            l67Var.e = true;
            if (this.l) {
                d(l67Var);
            }
        }
    }
}
