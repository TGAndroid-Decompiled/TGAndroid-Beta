package defpackage;
public class g3a extends c2 implements n03 {
    public final qz2 e;

    public g3a(qz2 qz2Var, d03 d03Var) {
        super(d03Var, true);
        this.e = qz2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        vhc.c(d1f.a(this.e), bae.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(bae.a(obj));
    }

    @Override
    public final n03 getCallerFrame() {
        qz2 qz2Var = this.e;
        if (qz2Var instanceof n03) {
            return (n03) qz2Var;
        }
        return null;
    }
}
