package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class u77 {
    public final mq8 a;
    public final uc3 b;
    public final pa4 f;
    public final jc3 i;
    public final krb j;
    public boolean l;
    public xta k = new xta();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public u77(pa4 pa4Var, jc3 jc3Var, krb krbVar, mq8 mq8Var, uc3 uc3Var) {
        this.a = mq8Var;
        this.b = uc3Var;
        this.f = pa4Var;
        this.i = jc3Var;
        this.j = krbVar;
    }

    public final dqe a(int i, ArrayList arrayList, xta xtaVar) {
        if (!arrayList.isEmpty()) {
            this.k = xtaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                t77 t77Var = (t77) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    t77 t77Var2 = (t77) arrayList2.get(i2 - 1);
                    t77Var.d = t77Var2.a.o.e.o() + t77Var2.d;
                    t77Var.e = false;
                    t77Var.c.clear();
                } else {
                    t77Var.d = 0;
                    t77Var.e = false;
                    t77Var.c.clear();
                }
                int o = t77Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((t77) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, t77Var);
                this.e.put(t77Var.b, t77Var);
                if (this.l) {
                    e(t77Var);
                    if (this.d.isEmpty()) {
                        this.h.add(t77Var);
                    } else {
                        s77 s77Var = (s77) this.g.get(t77Var);
                        if (s77Var != null) {
                            s77Var.a.d(s77Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final dqe b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return dqe.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            t77 t77Var = (t77) arrayList.get(i2);
            t77Var.d = i;
            i += t77Var.a.o.e.o();
        }
        return new vq8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            t77 t77Var = (t77) it.next();
            if (t77Var.c.isEmpty()) {
                s77 s77Var = (s77) this.g.get(t77Var);
                if (s77Var != null) {
                    s77Var.a.d(s77Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(t77 t77Var) {
        if (t77Var.e && t77Var.c.isEmpty()) {
            s77 s77Var = (s77) this.g.remove(t77Var);
            s77Var.getClass();
            r77 r77Var = s77Var.c;
            ri0 ri0Var = s77Var.a;
            ri0Var.p(s77Var.b);
            ri0Var.s(r77Var);
            ri0Var.r(r77Var);
            this.h.remove(t77Var);
        }
    }

    public final void e(t77 t77Var) {
        nt6 nt6Var = t77Var.a;
        ?? r1 = new i77() {
            @Override
            public final void a(ri0 ri0Var, dqe dqeVar) {
                krb krbVar = u77.this.f.h;
                krbVar.i(2);
                krbVar.j(22);
            }
        };
        r77 r77Var = new r77(this, t77Var);
        this.g.put(t77Var, new s77(nt6Var, r1, r77Var));
        Handler handler = new Handler(lbf.B(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = r77Var;
        ((CopyOnWriteArrayList) nt6Var.c.d).add(obj);
        Handler handler2 = new Handler(lbf.B(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = nt6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = r77Var;
        copyOnWriteArrayList.add(obj2);
        nt6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            t77 t77Var = (t77) arrayList.remove(i3);
            this.e.remove(t77Var.b);
            int i4 = -t77Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((t77) arrayList.get(i5)).d += i4;
            }
            t77Var.e = true;
            if (this.l) {
                d(t77Var);
            }
        }
    }
}
