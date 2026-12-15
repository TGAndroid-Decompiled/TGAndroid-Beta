package defpackage;
public class j3a extends c2 implements n03 {
    public final qz2 e;

    public j3a(qz2 qz2Var, d03 d03Var) {
        super(d03Var, true);
        this.e = qz2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        zhc.c(h1f.a(this.e), fae.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(fae.a(obj));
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
