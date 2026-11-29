package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class us3 {
    public final int a;
    public final s17 b;
    public final CopyOnWriteArrayList c;

    public us3(CopyOnWriteArrayList copyOnWriteArrayList, int i, s17 s17Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = s17Var;
    }

    public final void a(yk2 yk2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ts3 ts3Var = (ts3) it.next();
            ifc.X(ts3Var.a, new iw2(this, ts3Var.b, yk2Var, (byte) 16));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ts3 ts3Var = (ts3) it.next();
            ifc.X(ts3Var.a, new ss3(this, ts3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ts3 ts3Var = (ts3) it.next();
            ifc.X(ts3Var.a, new vc4(this, ts3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ts3 ts3Var = (ts3) it.next();
            ifc.X(ts3Var.a, new iw2(this, ts3Var.b, exc, (byte) 15));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ts3 ts3Var = (ts3) it.next();
            ifc.X(ts3Var.a, new ss3(this, ts3Var.b, (byte) 0));
        }
    }
}
