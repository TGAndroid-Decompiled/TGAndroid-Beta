package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class mu3 {
    public final int a;
    public final c67 b;
    public final CopyOnWriteArrayList c;

    public mu3(CopyOnWriteArrayList copyOnWriteArrayList, int i, c67 c67Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = c67Var;
    }

    public final void a(bm2 bm2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            lu3 lu3Var = (lu3) it.next();
            smc.X(lu3Var.a, new g33(this, lu3Var.b, bm2Var, (byte) 13));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            lu3 lu3Var = (lu3) it.next();
            smc.X(lu3Var.a, new ku3(this, lu3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            lu3 lu3Var = (lu3) it.next();
            smc.X(lu3Var.a, new sf4(this, lu3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            lu3 lu3Var = (lu3) it.next();
            smc.X(lu3Var.a, new g33(this, lu3Var.b, exc, (byte) 12));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            lu3 lu3Var = (lu3) it.next();
            smc.X(lu3Var.a, new ku3(this, lu3Var.b, (byte) 0));
        }
    }
}
