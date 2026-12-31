package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class mt3 {
    public final int a;
    public final k37 b;
    public final CopyOnWriteArrayList c;

    public mt3(CopyOnWriteArrayList copyOnWriteArrayList, int i, k37 k37Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = k37Var;
    }

    public final void a(ojh ojhVar) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            lt3 lt3Var = (lt3) it.next();
            pjf.c0(lt3Var.a, new ov2(this, lt3Var.b, ojhVar, (byte) 15));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            lt3 lt3Var = (lt3) it.next();
            pjf.c0(lt3Var.a, new kt3(this, lt3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            lt3 lt3Var = (lt3) it.next();
            pjf.c0(lt3Var.a, new he4(this, lt3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            lt3 lt3Var = (lt3) it.next();
            pjf.c0(lt3Var.a, new ov2(this, lt3Var.b, exc, (byte) 14));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            lt3 lt3Var = (lt3) it.next();
            pjf.c0(lt3Var.a, new kt3(this, lt3Var.b, (byte) 0));
        }
    }
}
