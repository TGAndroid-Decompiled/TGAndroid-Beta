package defpackage;
public class sw9 extends c2 implements fy2 {
    public final ix2 e;

    public sw9(ix2 ix2Var, vx2 vx2Var) {
        super(vx2Var, true);
        this.e = ix2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        iac.c(use.a(this.e), m0e.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(m0e.a(obj));
    }

    @Override
    public final fy2 getCallerFrame() {
        ix2 ix2Var = this.e;
        if (ix2Var instanceof fy2) {
            return (fy2) ix2Var;
        }
        return null;
    }
}
