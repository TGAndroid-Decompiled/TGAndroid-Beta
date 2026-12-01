package defpackage;

import java.util.HashSet;
import java.util.Iterator;
public final class bsf {
    public final ae1 a;

    public bsf(ae1 ae1Var) {
        this.a = ae1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bsf) it.next()).a();
        }
    }

    public final void b(int i) {
        ae1 ae1Var = this.a;
        ae1.g(ae1Var, i);
        ae1Var.d(i);
        Iterator it = new HashSet(ae1Var.d).iterator();
        while (it.hasNext()) {
            ((bsf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bsf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bsf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bsf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bsf) it.next()).f();
        }
    }
}
