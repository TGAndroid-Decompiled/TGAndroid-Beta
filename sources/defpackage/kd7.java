package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class kd7 {
    public final ex8 a;
    public final qf3 b;
    public final de4 f;
    public final ff3 i;
    public final a1c j;
    public boolean l;
    public c3b k = new c3b();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public kd7(de4 de4Var, ff3 ff3Var, a1c a1cVar, ex8 ex8Var, qf3 qf3Var) {
        this.a = ex8Var;
        this.b = qf3Var;
        this.f = de4Var;
        this.i = ff3Var;
        this.j = a1cVar;
    }

    public final awd a(int i, ArrayList arrayList, c3b c3bVar) {
        if (!arrayList.isEmpty()) {
            this.k = c3bVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                jd7 jd7Var = (jd7) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    jd7 jd7Var2 = (jd7) arrayList2.get(i2 - 1);
                    jd7Var.d = jd7Var2.a.o.e.o() + jd7Var2.d;
                    jd7Var.e = false;
                    jd7Var.c.clear();
                } else {
                    jd7Var.d = 0;
                    jd7Var.e = false;
                    jd7Var.c.clear();
                }
                int o = jd7Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((jd7) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, jd7Var);
                this.e.put(jd7Var.b, jd7Var);
                if (this.l) {
                    e(jd7Var);
                    if (this.d.isEmpty()) {
                        this.h.add(jd7Var);
                    } else {
                        id7 id7Var = (id7) this.g.get(jd7Var);
                        if (id7Var != null) {
                            id7Var.a.d(id7Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final awd b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return awd.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jd7 jd7Var = (jd7) arrayList.get(i2);
            jd7Var.d = i;
            i += jd7Var.a.o.e.o();
        }
        return new nx8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            jd7 jd7Var = (jd7) it.next();
            if (jd7Var.c.isEmpty()) {
                id7 id7Var = (id7) this.g.get(jd7Var);
                if (id7Var != null) {
                    id7Var.a.d(id7Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(jd7 jd7Var) {
        if (jd7Var.e && jd7Var.c.isEmpty()) {
            id7 id7Var = (id7) this.g.remove(jd7Var);
            id7Var.getClass();
            hd7 hd7Var = id7Var.c;
            kj0 kj0Var = id7Var.a;
            kj0Var.p(id7Var.b);
            kj0Var.s(hd7Var);
            kj0Var.r(hd7Var);
            this.h.remove(jd7Var);
        }
    }

    public final void e(jd7 jd7Var) {
        ez6 ez6Var = jd7Var.a;
        ?? r1 = new yc7() {
            @Override
            public final void a(kj0 kj0Var, awd awdVar) {
                a1c a1cVar = kd7.this.f.h;
                a1cVar.i(2);
                a1cVar.j(22);
            }
        };
        hd7 hd7Var = new hd7(this, jd7Var);
        this.g.put(jd7Var, new id7(ez6Var, r1, hd7Var));
        Handler handler = new Handler(ghe.B(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = hd7Var;
        ((CopyOnWriteArrayList) ez6Var.c.d).add(obj);
        Handler handler2 = new Handler(ghe.B(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = ez6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = hd7Var;
        copyOnWriteArrayList.add(obj2);
        ez6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            jd7 jd7Var = (jd7) arrayList.remove(i3);
            this.e.remove(jd7Var.b);
            int i4 = -jd7Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((jd7) arrayList.get(i5)).d += i4;
            }
            jd7Var.e = true;
            if (this.l) {
                d(jd7Var);
            }
        }
    }
}
