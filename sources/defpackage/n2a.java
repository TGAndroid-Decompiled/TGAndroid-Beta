package defpackage;
public class n2a extends b2 implements rz2 {
    public final uy2 e;

    public n2a(uy2 uy2Var, hz2 hz2Var) {
        super(hz2Var, true);
        this.e = uy2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        l1g.a(dph.a(this.e), sch.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(sch.a(obj));
    }

    @Override
    public final rz2 getCallerFrame() {
        uy2 uy2Var = this.e;
        if (uy2Var instanceof rz2) {
            return (rz2) uy2Var;
        }
        return null;
    }
}
