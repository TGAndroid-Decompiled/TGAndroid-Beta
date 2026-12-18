package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class fc7 {
    public final wv8 a;
    public final ve3 b;
    public final fd4 f;
    public final je3 i;
    public final fzb j;
    public boolean l;
    public w1b k = new w1b();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public fc7(fd4 fd4Var, je3 je3Var, fzb fzbVar, wv8 wv8Var, ve3 ve3Var) {
        this.a = wv8Var;
        this.b = ve3Var;
        this.f = fd4Var;
        this.i = je3Var;
        this.j = fzbVar;
    }

    public final uac a(int i, ArrayList arrayList, w1b w1bVar) {
        if (!arrayList.isEmpty()) {
            this.k = w1bVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                ec7 ec7Var = (ec7) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    ec7 ec7Var2 = (ec7) arrayList2.get(i2 - 1);
                    ec7Var.d = ec7Var2.a.o.e.o() + ec7Var2.d;
                    ec7Var.e = false;
                    ec7Var.c.clear();
                } else {
                    ec7Var.d = 0;
                    ec7Var.e = false;
                    ec7Var.c.clear();
                }
                int o = ec7Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((ec7) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, ec7Var);
                this.e.put(ec7Var.b, ec7Var);
                if (this.l) {
                    e(ec7Var);
                    if (this.d.isEmpty()) {
                        this.h.add(ec7Var);
                    } else {
                        dc7 dc7Var = (dc7) this.g.get(ec7Var);
                        if (dc7Var != null) {
                            dc7Var.a.d(dc7Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final uac b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return uac.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ec7 ec7Var = (ec7) arrayList.get(i2);
            ec7Var.d = i;
            i += ec7Var.a.o.e.o();
        }
        return new fw8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ec7 ec7Var = (ec7) it.next();
            if (ec7Var.c.isEmpty()) {
                dc7 dc7Var = (dc7) this.g.get(ec7Var);
                if (dc7Var != null) {
                    dc7Var.a.d(dc7Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(ec7 ec7Var) {
        if (ec7Var.e && ec7Var.c.isEmpty()) {
            dc7 dc7Var = (dc7) this.g.remove(ec7Var);
            dc7Var.getClass();
            cc7 cc7Var = dc7Var.c;
            ni0 ni0Var = dc7Var.a;
            ni0Var.p(dc7Var.b);
            ni0Var.s(cc7Var);
            ni0Var.r(cc7Var);
            this.h.remove(ec7Var);
        }
    }

    public final void e(ec7 ec7Var) {
        by6 by6Var = ec7Var.a;
        ?? r1 = new tb7() {
            @Override
            public final void a(ni0 ni0Var, uac uacVar) {
                fzb fzbVar = fc7.this.f.h;
                fzbVar.i(2);
                fzbVar.j(22);
            }
        };
        cc7 cc7Var = new cc7(this, ec7Var);
        this.g.put(ec7Var, new dc7(by6Var, r1, cc7Var));
        Handler handler = new Handler(ovc.B(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = cc7Var;
        ((CopyOnWriteArrayList) by6Var.c.d).add(obj);
        Handler handler2 = new Handler(ovc.B(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = by6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = cc7Var;
        copyOnWriteArrayList.add(obj2);
        by6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            ec7 ec7Var = (ec7) arrayList.remove(i3);
            this.e.remove(ec7Var.b);
            int i4 = -ec7Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((ec7) arrayList.get(i5)).d += i4;
            }
            ec7Var.e = true;
            if (this.l) {
                d(ec7Var);
            }
        }
    }
}
