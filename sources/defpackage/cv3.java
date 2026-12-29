package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class cv3 {
    public final int a;
    public final h77 b;
    public final CopyOnWriteArrayList c;

    public cv3(CopyOnWriteArrayList copyOnWriteArrayList, int i, h77 h77Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = h77Var;
    }

    public final void a(lo7 lo7Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            bv3 bv3Var = (bv3) it.next();
            lbf.c0(bv3Var.a, new ex2(this, bv3Var.b, lo7Var, (byte) 15));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            bv3 bv3Var = (bv3) it.next();
            lbf.c0(bv3Var.a, new av3(this, bv3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            bv3 bv3Var = (bv3) it.next();
            lbf.c0(bv3Var.a, new lg4(this, bv3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            bv3 bv3Var = (bv3) it.next();
            lbf.c0(bv3Var.a, new ex2(this, bv3Var.b, exc, (byte) 14));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            bv3 bv3Var = (bv3) it.next();
            lbf.c0(bv3Var.a, new av3(this, bv3Var.b, (byte) 0));
        }
    }
}
