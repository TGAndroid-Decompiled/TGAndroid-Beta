package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class lu3 {
    public final int a;
    public final z57 b;
    public final CopyOnWriteArrayList c;

    public lu3(CopyOnWriteArrayList copyOnWriteArrayList, int i, z57 z57Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = z57Var;
    }

    public final void a(bm2 bm2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ku3 ku3Var = (ku3) it.next();
            nmc.X(ku3Var.a, new g33(this, ku3Var.b, bm2Var, (byte) 13));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ku3 ku3Var = (ku3) it.next();
            nmc.X(ku3Var.a, new ju3(this, ku3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ku3 ku3Var = (ku3) it.next();
            nmc.X(ku3Var.a, new rf4(this, ku3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ku3 ku3Var = (ku3) it.next();
            nmc.X(ku3Var.a, new g33(this, ku3Var.b, exc, (byte) 12));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ku3 ku3Var = (ku3) it.next();
            nmc.X(ku3Var.a, new ju3(this, ku3Var.b, (byte) 0));
        }
    }
}
