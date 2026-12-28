package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class bv3 {
    public final int a;
    public final a67 b;
    public final CopyOnWriteArrayList c;

    public bv3(CopyOnWriteArrayList copyOnWriteArrayList, int i, a67 a67Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = a67Var;
    }

    public final void a(gn7 gn7Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            av3 av3Var = (av3) it.next();
            t7f.c0(av3Var.a, new u03(this, av3Var.b, gn7Var, (byte) 14));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            av3 av3Var = (av3) it.next();
            t7f.c0(av3Var.a, new zu3(this, av3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            av3 av3Var = (av3) it.next();
            t7f.c0(av3Var.a, new kg4(this, av3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            av3 av3Var = (av3) it.next();
            t7f.c0(av3Var.a, new u03(this, av3Var.b, exc, (byte) 13));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            av3 av3Var = (av3) it.next();
            t7f.c0(av3Var.a, new zu3(this, av3Var.b, (byte) 0));
        }
    }
}
