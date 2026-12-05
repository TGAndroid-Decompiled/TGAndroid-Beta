package defpackage;
public class a1a extends c2 implements tz2 {
    public final wy2 e;

    public a1a(wy2 wy2Var, jz2 jz2Var) {
        super(jz2Var, true);
        this.e = wy2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        gfc.c(hye.a(this.e), b7e.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(b7e.a(obj));
    }

    @Override
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.e;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }
}
