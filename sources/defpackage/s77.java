package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class s77 {
    public final vq8 a;
    public final bd3 b;
    public final y94 f;
    public final uc3 i;
    public final ktb j;
    public boolean l;
    public tva k = new tva();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public s77(y94 y94Var, uc3 uc3Var, ktb ktbVar, vq8 vq8Var, bd3 bd3Var) {
        this.a = vq8Var;
        this.b = bd3Var;
        this.f = y94Var;
        this.i = uc3Var;
        this.j = ktbVar;
    }

    public final y4c a(int i, ArrayList arrayList, tva tvaVar) {
        if (!arrayList.isEmpty()) {
            this.k = tvaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                r77 r77Var = (r77) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    r77 r77Var2 = (r77) arrayList2.get(i2 - 1);
                    r77Var.d = r77Var2.a.o.e.o() + r77Var2.d;
                    r77Var.e = false;
                    r77Var.c.clear();
                } else {
                    r77Var.d = 0;
                    r77Var.e = false;
                    r77Var.c.clear();
                }
                int o = r77Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((r77) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, r77Var);
                this.e.put(r77Var.b, r77Var);
                if (this.l) {
                    e(r77Var);
                    if (this.d.isEmpty()) {
                        this.h.add(r77Var);
                    } else {
                        q77 q77Var = (q77) this.g.get(r77Var);
                        if (q77Var != null) {
                            q77Var.a.d(q77Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final y4c b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return y4c.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            r77 r77Var = (r77) arrayList.get(i2);
            r77Var.d = i;
            i += r77Var.a.o.e.o();
        }
        return new er8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            r77 r77Var = (r77) it.next();
            if (r77Var.c.isEmpty()) {
                q77 q77Var = (q77) this.g.get(r77Var);
                if (q77Var != null) {
                    q77Var.a.d(q77Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(r77 r77Var) {
        if (r77Var.e && r77Var.c.isEmpty()) {
            q77 q77Var = (q77) this.g.remove(r77Var);
            q77Var.getClass();
            p77 p77Var = q77Var.c;
            bi0 bi0Var = q77Var.a;
            bi0Var.p(q77Var.b);
            bi0Var.s(p77Var);
            bi0Var.r(p77Var);
            this.h.remove(r77Var);
        }
    }

    public final void e(r77 r77Var) {
        kt6 kt6Var = r77Var.a;
        ?? r1 = new g77() {
            @Override
            public final void a(bi0 bi0Var, y4c y4cVar) {
                ktb ktbVar = s77.this.f.h;
                ktbVar.g(2);
                ktbVar.h(22);
            }
        };
        p77 p77Var = new p77(this, r77Var);
        this.g.put(r77Var, new q77(kt6Var, r1, p77Var));
        Handler handler = new Handler(spc.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = p77Var;
        ((CopyOnWriteArrayList) kt6Var.c.d).add(obj);
        Handler handler2 = new Handler(spc.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = kt6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = p77Var;
        copyOnWriteArrayList.add(obj2);
        kt6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            r77 r77Var = (r77) arrayList.remove(i3);
            this.e.remove(r77Var.b);
            int i4 = -r77Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((r77) arrayList.get(i5)).d += i4;
            }
            r77Var.e = true;
            if (this.l) {
                d(r77Var);
            }
        }
    }
}
