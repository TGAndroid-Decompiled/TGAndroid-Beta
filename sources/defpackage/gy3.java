package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class gy3 {
    public final int a;
    public final qc7 b;
    public final CopyOnWriteArrayList c;

    public gy3(CopyOnWriteArrayList copyOnWriteArrayList, int i, qc7 qc7Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = qc7Var;
    }

    public final void a(f6g f6gVar) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            fy3 fy3Var = (fy3) it.next();
            swc.c0(fy3Var.a, new v33(this, fy3Var.b, f6gVar, (byte) 14));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            fy3 fy3Var = (fy3) it.next();
            swc.c0(fy3Var.a, new ey3(this, fy3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            fy3 fy3Var = (fy3) it.next();
            swc.c0(fy3Var.a, new hk4(this, fy3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            fy3 fy3Var = (fy3) it.next();
            swc.c0(fy3Var.a, new v33(this, fy3Var.b, exc, (byte) 13));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            fy3 fy3Var = (fy3) it.next();
            swc.c0(fy3Var.a, new ey3(this, fy3Var.b, (byte) 0));
        }
    }
}
