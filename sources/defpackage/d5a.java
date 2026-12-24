package defpackage;
public class d5a extends c2 implements k03 {
    public final nz2 e;

    public d5a(nz2 nz2Var, a03 a03Var) {
        super(a03Var, true);
        this.e = nz2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        k88.b(m4f.a(this.e), ade.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(ade.a(obj));
    }

    @Override
    public final k03 getCallerFrame() {
        nz2 nz2Var = this.e;
        if (nz2Var instanceof k03) {
            return (k03) nz2Var;
        }
        return null;
    }
}
