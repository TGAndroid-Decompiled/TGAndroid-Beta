package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class iy3 {
    public final int a;
    public final fd7 b;
    public final CopyOnWriteArrayList c;

    public iy3(CopyOnWriteArrayList copyOnWriteArrayList, int i, fd7 fd7Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = fd7Var;
    }

    public final void a(o7g o7gVar) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            hy3 hy3Var = (hy3) it.next();
            ayc.c0(hy3Var.a, new x33(this, hy3Var.b, o7gVar, (byte) 14));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            hy3 hy3Var = (hy3) it.next();
            ayc.c0(hy3Var.a, new gy3(this, hy3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            hy3 hy3Var = (hy3) it.next();
            ayc.c0(hy3Var.a, new jk4(this, hy3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            hy3 hy3Var = (hy3) it.next();
            ayc.c0(hy3Var.a, new x33(this, hy3Var.b, exc, (byte) 13));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            hy3 hy3Var = (hy3) it.next();
            ayc.c0(hy3Var.a, new gy3(this, hy3Var.b, (byte) 0));
        }
    }
}
