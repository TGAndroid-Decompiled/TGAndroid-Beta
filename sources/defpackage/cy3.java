package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class cy3 {
    public final int a;
    public final xc7 b;
    public final CopyOnWriteArrayList c;

    public cy3(CopyOnWriteArrayList copyOnWriteArrayList, int i, xc7 xc7Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = xc7Var;
    }

    public final void a(vqh vqhVar) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            by3 by3Var = (by3) it.next();
            ghe.c0(by3Var.a, new p33(this, by3Var.b, vqhVar, (byte) 14));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            by3 by3Var = (by3) it.next();
            ghe.c0(by3Var.a, new ay3(this, by3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            by3 by3Var = (by3) it.next();
            ghe.c0(by3Var.a, new ck4(this, by3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            by3 by3Var = (by3) it.next();
            ghe.c0(by3Var.a, new p33(this, by3Var.b, exc, (byte) 13));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            by3 by3Var = (by3) it.next();
            ghe.c0(by3Var.a, new ay3(this, by3Var.b, (byte) 0));
        }
    }
}
