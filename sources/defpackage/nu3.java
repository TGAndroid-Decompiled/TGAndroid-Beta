package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class nu3 {
    public final int a;
    public final f77 b;
    public final CopyOnWriteArrayList c;

    public nu3(CopyOnWriteArrayList copyOnWriteArrayList, int i, f77 f77Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = f77Var;
    }

    public final void a(bm2 bm2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            mu3 mu3Var = (mu3) it.next();
            spc.X(mu3Var.a, new n13(this, mu3Var.b, bm2Var, (byte) 14));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            mu3 mu3Var = (mu3) it.next();
            spc.X(mu3Var.a, new lu3(this, mu3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            mu3 mu3Var = (mu3) it.next();
            spc.X(mu3Var.a, new pf4(this, mu3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            mu3 mu3Var = (mu3) it.next();
            spc.X(mu3Var.a, new n13(this, mu3Var.b, exc, (byte) 13));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            mu3 mu3Var = (mu3) it.next();
            spc.X(mu3Var.a, new lu3(this, mu3Var.b, (byte) 0));
        }
    }
}
