package defpackage;
public class cz9 extends c2 implements az2 {
    public final dy2 e;

    public cz9(dy2 dy2Var, qy2 qy2Var) {
        super(qy2Var, true);
        this.e = dy2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        ucc.c(sve.a(this.e), m4e.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(m4e.a(obj));
    }

    @Override
    public final az2 getCallerFrame() {
        dy2 dy2Var = this.e;
        if (dy2Var instanceof az2) {
            return (az2) dy2Var;
        }
        return null;
    }
}
