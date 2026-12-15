package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class ju3 {
    public final int a;
    public final w57 b;
    public final CopyOnWriteArrayList c;

    public ju3(CopyOnWriteArrayList copyOnWriteArrayList, int i, w57 w57Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = w57Var;
    }

    public final void a(bm2 bm2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            iu3 iu3Var = (iu3) it.next();
            gmc.X(iu3Var.a, new g33(this, iu3Var.b, bm2Var, (byte) 13));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            iu3 iu3Var = (iu3) it.next();
            gmc.X(iu3Var.a, new hu3(this, iu3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            iu3 iu3Var = (iu3) it.next();
            gmc.X(iu3Var.a, new pf4(this, iu3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            iu3 iu3Var = (iu3) it.next();
            gmc.X(iu3Var.a, new g33(this, iu3Var.b, exc, (byte) 12));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            iu3 iu3Var = (iu3) it.next();
            gmc.X(iu3Var.a, new hu3(this, iu3Var.b, (byte) 0));
        }
    }
}
