package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class g47 {
    public final ol8 a;
    public final lc3 b;
    public final e94 f;
    public final ec3 i;
    public final tmb j;
    public boolean l;
    public gqa k = new gqa();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public g47(e94 e94Var, ec3 ec3Var, tmb tmbVar, ol8 ol8Var, lc3 lc3Var) {
        this.a = ol8Var;
        this.b = lc3Var;
        this.f = e94Var;
        this.i = ec3Var;
        this.j = tmbVar;
    }

    public final wxb a(int i, ArrayList arrayList, gqa gqaVar) {
        if (!arrayList.isEmpty()) {
            this.k = gqaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                f47 f47Var = (f47) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    f47 f47Var2 = (f47) arrayList2.get(i2 - 1);
                    f47Var.d = f47Var2.a.o.e.o() + f47Var2.d;
                    f47Var.e = false;
                    f47Var.c.clear();
                } else {
                    f47Var.d = 0;
                    f47Var.e = false;
                    f47Var.c.clear();
                }
                int o = f47Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((f47) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, f47Var);
                this.e.put(f47Var.b, f47Var);
                if (this.l) {
                    e(f47Var);
                    if (this.d.isEmpty()) {
                        this.h.add(f47Var);
                    } else {
                        e47 e47Var = (e47) this.g.get(f47Var);
                        if (e47Var != null) {
                            e47Var.a.d(e47Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final wxb b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return wxb.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            f47 f47Var = (f47) arrayList.get(i2);
            f47Var.d = i;
            i += f47Var.a.o.e.o();
        }
        return new xl8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            f47 f47Var = (f47) it.next();
            if (f47Var.c.isEmpty()) {
                e47 e47Var = (e47) this.g.get(f47Var);
                if (e47Var != null) {
                    e47Var.a.d(e47Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(f47 f47Var) {
        if (f47Var.e && f47Var.c.isEmpty()) {
            e47 e47Var = (e47) this.g.remove(f47Var);
            e47Var.getClass();
            d47 d47Var = e47Var.c;
            qh0 qh0Var = e47Var.a;
            qh0Var.p(e47Var.b);
            qh0Var.s(d47Var);
            qh0Var.r(d47Var);
            this.h.remove(f47Var);
        }
    }

    public final void e(f47 f47Var) {
        mp6 mp6Var = f47Var.a;
        ?? r1 = new u37() {
            @Override
            public final void a(qh0 qh0Var, wxb wxbVar) {
                tmb tmbVar = g47.this.f.h;
                tmbVar.g(2);
                tmbVar.h(22);
            }
        };
        d47 d47Var = new d47(this, f47Var);
        this.g.put(f47Var, new e47(mp6Var, r1, d47Var));
        Handler handler = new Handler(hic.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = d47Var;
        ((CopyOnWriteArrayList) mp6Var.c.d).add(obj);
        Handler handler2 = new Handler(hic.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = mp6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = d47Var;
        copyOnWriteArrayList.add(obj2);
        mp6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            f47 f47Var = (f47) arrayList.remove(i3);
            this.e.remove(f47Var.b);
            int i4 = -f47Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((f47) arrayList.get(i5)).d += i4;
            }
            f47Var.e = true;
            if (this.l) {
                d(f47Var);
            }
        }
    }
}
