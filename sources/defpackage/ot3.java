package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class ot3 {
    public final int a;
    public final t37 b;
    public final CopyOnWriteArrayList c;

    public ot3(CopyOnWriteArrayList copyOnWriteArrayList, int i, t37 t37Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = t37Var;
    }

    public final void a(hl2 hl2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            nt3 nt3Var = (nt3) it.next();
            hic.X(nt3Var.a, new ex2(this, nt3Var.b, hl2Var, (byte) 15));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            nt3 nt3Var = (nt3) it.next();
            hic.X(nt3Var.a, new mt3(this, nt3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            nt3 nt3Var = (nt3) it.next();
            hic.X(nt3Var.a, new le4(this, nt3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            nt3 nt3Var = (nt3) it.next();
            hic.X(nt3Var.a, new ex2(this, nt3Var.b, exc, (byte) 14));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            nt3 nt3Var = (nt3) it.next();
            hic.X(nt3Var.a, new mt3(this, nt3Var.b, (byte) 0));
        }
    }
}
