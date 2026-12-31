package defpackage;
public class ky9 extends b2 implements ey2 {
    public final hx2 e;

    public ky9(hx2 hx2Var, ux2 ux2Var) {
        super(ux2Var, true);
        this.e = hx2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        pef.c(c1i.a(this.e), fph.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(fph.a(obj));
    }

    @Override
    public final ey2 getCallerFrame() {
        hx2 hx2Var = this.e;
        if (hx2Var instanceof ey2) {
            return (ey2) hx2Var;
        }
        return null;
    }
}
