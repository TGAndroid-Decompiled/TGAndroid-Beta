package defpackage;
public class fca extends b2 implements m23 {
    public final p13 e;

    public fca(p13 p13Var, c23 c23Var) {
        super(c23Var, true);
        this.e = p13Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        ace.c(uxg.a(this.e), hlg.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(hlg.a(obj));
    }

    @Override
    public final m23 getCallerFrame() {
        p13 p13Var = this.e;
        if (p13Var instanceof m23) {
            return (m23) p13Var;
        }
        return null;
    }
}
