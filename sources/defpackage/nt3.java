package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class nt3 {
    public final int a;
    public final r37 b;
    public final CopyOnWriteArrayList c;

    public nt3(CopyOnWriteArrayList copyOnWriteArrayList, int i, r37 r37Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = r37Var;
    }

    public final void a(gl2 gl2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            mt3 mt3Var = (mt3) it.next();
            gic.X(mt3Var.a, new dx2(this, mt3Var.b, gl2Var, (byte) 15));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            mt3 mt3Var = (mt3) it.next();
            gic.X(mt3Var.a, new lt3(this, mt3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            mt3 mt3Var = (mt3) it.next();
            gic.X(mt3Var.a, new ke4(this, mt3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            mt3 mt3Var = (mt3) it.next();
            gic.X(mt3Var.a, new dx2(this, mt3Var.b, exc, (byte) 14));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            mt3 mt3Var = (mt3) it.next();
            gic.X(mt3Var.a, new lt3(this, mt3Var.b, (byte) 0));
        }
    }
}
