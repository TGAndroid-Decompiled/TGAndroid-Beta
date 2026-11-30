package defpackage;
public class ay9 extends c2 implements hy2 {
    public final kx2 e;

    public ay9(kx2 kx2Var, xx2 xx2Var) {
        super(xx2Var, true);
        this.e = kx2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        pbc.c(pue.a(this.e), d3e.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(d3e.a(obj));
    }

    @Override
    public final hy2 getCallerFrame() {
        kx2 kx2Var = this.e;
        if (kx2Var instanceof hy2) {
            return (hy2) kx2Var;
        }
        return null;
    }
}
