package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class vt3 {
    public final int a;
    public final b57 b;
    public final CopyOnWriteArrayList c;

    public vt3(CopyOnWriteArrayList copyOnWriteArrayList, int i, b57 b57Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = b57Var;
    }

    public final void a(pl2 pl2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ut3 ut3Var = (ut3) it.next();
            nkc.X(ut3Var.a, new d13(this, ut3Var.b, pl2Var, (byte) 14));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ut3 ut3Var = (ut3) it.next();
            nkc.X(ut3Var.a, new tt3(this, ut3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ut3 ut3Var = (ut3) it.next();
            nkc.X(ut3Var.a, new bf4(this, ut3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ut3 ut3Var = (ut3) it.next();
            nkc.X(ut3Var.a, new d13(this, ut3Var.b, exc, (byte) 13));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ut3 ut3Var = (ut3) it.next();
            nkc.X(ut3Var.a, new tt3(this, ut3Var.b, (byte) 0));
        }
    }
}
