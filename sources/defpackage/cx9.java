package defpackage;
public class cx9 extends c2 implements cz2 {
    public final fy2 e;

    public cx9(fy2 fy2Var, sy2 sy2Var) {
        super(sy2Var, true);
        this.e = fy2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        tac.c(hte.a(this.e), r1e.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(r1e.a(obj));
    }

    @Override
    public final cz2 getCallerFrame() {
        fy2 fy2Var = this.e;
        if (fy2Var instanceof cz2) {
            return (cz2) fy2Var;
        }
        return null;
    }
}
