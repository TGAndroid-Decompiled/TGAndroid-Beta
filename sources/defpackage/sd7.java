package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class sd7 {
    public final jx8 a;
    public final yf3 b;
    public final ke4 f;
    public final nf3 i;
    public final h1c j;
    public boolean l;
    public k3b k = new k3b();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public sd7(ke4 ke4Var, nf3 nf3Var, h1c h1cVar, jx8 jx8Var, yf3 yf3Var) {
        this.a = jx8Var;
        this.b = yf3Var;
        this.f = ke4Var;
        this.i = nf3Var;
        this.j = h1cVar;
    }

    public final wcc a(int i, ArrayList arrayList, k3b k3bVar) {
        if (!arrayList.isEmpty()) {
            this.k = k3bVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                rd7 rd7Var = (rd7) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    rd7 rd7Var2 = (rd7) arrayList2.get(i2 - 1);
                    rd7Var.d = rd7Var2.a.o.e.o() + rd7Var2.d;
                    rd7Var.e = false;
                    rd7Var.c.clear();
                } else {
                    rd7Var.d = 0;
                    rd7Var.e = false;
                    rd7Var.c.clear();
                }
                int o = rd7Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((rd7) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, rd7Var);
                this.e.put(rd7Var.b, rd7Var);
                if (this.l) {
                    e(rd7Var);
                    if (this.d.isEmpty()) {
                        this.h.add(rd7Var);
                    } else {
                        qd7 qd7Var = (qd7) this.g.get(rd7Var);
                        if (qd7Var != null) {
                            qd7Var.a.d(qd7Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final wcc b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return wcc.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            rd7 rd7Var = (rd7) arrayList.get(i2);
            rd7Var.d = i;
            i += rd7Var.a.o.e.o();
        }
        return new sx8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            rd7 rd7Var = (rd7) it.next();
            if (rd7Var.c.isEmpty()) {
                qd7 qd7Var = (qd7) this.g.get(rd7Var);
                if (qd7Var != null) {
                    qd7Var.a.d(qd7Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(rd7 rd7Var) {
        if (rd7Var.e && rd7Var.c.isEmpty()) {
            qd7 qd7Var = (qd7) this.g.remove(rd7Var);
            qd7Var.getClass();
            pd7 pd7Var = qd7Var.c;
            nj0 nj0Var = qd7Var.a;
            nj0Var.p(qd7Var.b);
            nj0Var.s(pd7Var);
            nj0Var.r(pd7Var);
            this.h.remove(rd7Var);
        }
    }

    public final void e(rd7 rd7Var) {
        mz6 mz6Var = rd7Var.a;
        ?? r1 = new gd7() {
            @Override
            public final void a(nj0 nj0Var, wcc wccVar) {
                h1c h1cVar = sd7.this.f.h;
                h1cVar.i(2);
                h1cVar.j(22);
            }
        };
        pd7 pd7Var = new pd7(this, rd7Var);
        this.g.put(rd7Var, new qd7(mz6Var, r1, pd7Var));
        Handler handler = new Handler(ayc.B(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = pd7Var;
        ((CopyOnWriteArrayList) mz6Var.c.d).add(obj);
        Handler handler2 = new Handler(ayc.B(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = mz6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = pd7Var;
        copyOnWriteArrayList.add(obj2);
        mz6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            rd7 rd7Var = (rd7) arrayList.remove(i3);
            this.e.remove(rd7Var.b);
            int i4 = -rd7Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((rd7) arrayList.get(i5)).d += i4;
            }
            rd7Var.e = true;
            if (this.l) {
                d(rd7Var);
            }
        }
    }
}
