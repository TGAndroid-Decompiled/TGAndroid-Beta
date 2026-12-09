package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class a67 {
    public final jo8 a;
    public final uc3 b;
    public final l94 f;
    public final nc3 i;
    public final kpb j;
    public boolean l;
    public vsa k = new vsa();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public a67(l94 l94Var, nc3 nc3Var, kpb kpbVar, jo8 jo8Var, uc3 uc3Var) {
        this.a = jo8Var;
        this.b = uc3Var;
        this.f = l94Var;
        this.i = nc3Var;
        this.j = kpbVar;
    }

    public final o0c a(int i, ArrayList arrayList, vsa vsaVar) {
        if (!arrayList.isEmpty()) {
            this.k = vsaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                z57 z57Var = (z57) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    z57 z57Var2 = (z57) arrayList2.get(i2 - 1);
                    z57Var.d = z57Var2.a.o.e.o() + z57Var2.d;
                    z57Var.e = false;
                    z57Var.c.clear();
                } else {
                    z57Var.d = 0;
                    z57Var.e = false;
                    z57Var.c.clear();
                }
                int o = z57Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((z57) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, z57Var);
                this.e.put(z57Var.b, z57Var);
                if (this.l) {
                    e(z57Var);
                    if (this.d.isEmpty()) {
                        this.h.add(z57Var);
                    } else {
                        y57 y57Var = (y57) this.g.get(z57Var);
                        if (y57Var != null) {
                            y57Var.a.d(y57Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final o0c b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return o0c.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            z57 z57Var = (z57) arrayList.get(i2);
            z57Var.d = i;
            i += z57Var.a.o.e.o();
        }
        return new so8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            z57 z57Var = (z57) it.next();
            if (z57Var.c.isEmpty()) {
                y57 y57Var = (y57) this.g.get(z57Var);
                if (y57Var != null) {
                    y57Var.a.d(y57Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(z57 z57Var) {
        if (z57Var.e && z57Var.c.isEmpty()) {
            y57 y57Var = (y57) this.g.remove(z57Var);
            y57Var.getClass();
            x57 x57Var = y57Var.c;
            ai0 ai0Var = y57Var.a;
            ai0Var.p(y57Var.b);
            ai0Var.s(x57Var);
            ai0Var.r(x57Var);
            this.h.remove(z57Var);
        }
    }

    public final void e(z57 z57Var) {
        jr6 jr6Var = z57Var.a;
        ?? r1 = new o57() {
            @Override
            public final void a(ai0 ai0Var, o0c o0cVar) {
                kpb kpbVar = a67.this.f.h;
                kpbVar.g(2);
                kpbVar.h(22);
            }
        };
        x57 x57Var = new x57(this, z57Var);
        this.g.put(z57Var, new y57(jr6Var, r1, x57Var));
        Handler handler = new Handler(wkc.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = x57Var;
        ((CopyOnWriteArrayList) jr6Var.c.d).add(obj);
        Handler handler2 = new Handler(wkc.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = jr6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = x57Var;
        copyOnWriteArrayList.add(obj2);
        jr6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            z57 z57Var = (z57) arrayList.remove(i3);
            this.e.remove(z57Var.b);
            int i4 = -z57Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((z57) arrayList.get(i5)).d += i4;
            }
            z57Var.e = true;
            if (this.l) {
                d(z57Var);
            }
        }
    }
}
