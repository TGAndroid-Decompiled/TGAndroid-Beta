package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class dd7 {
    public final jw8 a;
    public final wf3 b;
    public final ie4 f;
    public final lf3 i;
    public final a0c j;
    public boolean l;
    public k2b k = new k2b();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public dd7(ie4 ie4Var, lf3 lf3Var, a0c a0cVar, jw8 jw8Var, wf3 wf3Var) {
        this.a = jw8Var;
        this.b = wf3Var;
        this.f = ie4Var;
        this.i = lf3Var;
        this.j = a0cVar;
    }

    public final lbc a(int i, ArrayList arrayList, k2b k2bVar) {
        if (!arrayList.isEmpty()) {
            this.k = k2bVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                cd7 cd7Var = (cd7) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    cd7 cd7Var2 = (cd7) arrayList2.get(i2 - 1);
                    cd7Var.d = cd7Var2.a.o.e.o() + cd7Var2.d;
                    cd7Var.e = false;
                    cd7Var.c.clear();
                } else {
                    cd7Var.d = 0;
                    cd7Var.e = false;
                    cd7Var.c.clear();
                }
                int o = cd7Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((cd7) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, cd7Var);
                this.e.put(cd7Var.b, cd7Var);
                if (this.l) {
                    e(cd7Var);
                    if (this.d.isEmpty()) {
                        this.h.add(cd7Var);
                    } else {
                        bd7 bd7Var = (bd7) this.g.get(cd7Var);
                        if (bd7Var != null) {
                            bd7Var.a.d(bd7Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final lbc b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return lbc.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            cd7 cd7Var = (cd7) arrayList.get(i2);
            cd7Var.d = i;
            i += cd7Var.a.o.e.o();
        }
        return new sw8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            cd7 cd7Var = (cd7) it.next();
            if (cd7Var.c.isEmpty()) {
                bd7 bd7Var = (bd7) this.g.get(cd7Var);
                if (bd7Var != null) {
                    bd7Var.a.d(bd7Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(cd7 cd7Var) {
        if (cd7Var.e && cd7Var.c.isEmpty()) {
            bd7 bd7Var = (bd7) this.g.remove(cd7Var);
            bd7Var.getClass();
            ad7 ad7Var = bd7Var.c;
            nj0 nj0Var = bd7Var.a;
            nj0Var.p(bd7Var.b);
            nj0Var.s(ad7Var);
            nj0Var.r(ad7Var);
            this.h.remove(cd7Var);
        }
    }

    public final void e(cd7 cd7Var) {
        xy6 xy6Var = cd7Var.a;
        ?? r1 = new rc7() {
            @Override
            public final void a(nj0 nj0Var, lbc lbcVar) {
                a0c a0cVar = dd7.this.f.h;
                a0cVar.i(2);
                a0cVar.j(22);
            }
        };
        ad7 ad7Var = new ad7(this, cd7Var);
        this.g.put(cd7Var, new bd7(xy6Var, r1, ad7Var));
        Handler handler = new Handler(swc.B(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = ad7Var;
        ((CopyOnWriteArrayList) xy6Var.c.d).add(obj);
        Handler handler2 = new Handler(swc.B(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = xy6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = ad7Var;
        copyOnWriteArrayList.add(obj2);
        xy6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            cd7 cd7Var = (cd7) arrayList.remove(i3);
            this.e.remove(cd7Var.b);
            int i4 = -cd7Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((cd7) arrayList.get(i5)).d += i4;
            }
            cd7Var.e = true;
            if (this.l) {
                d(cd7Var);
            }
        }
    }
}
