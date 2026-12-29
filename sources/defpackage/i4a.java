package defpackage;
public class i4a extends b2 implements tz2 {
    public final wy2 e;

    public i4a(wy2 wy2Var, jz2 jz2Var) {
        super(jz2Var, true);
        this.e = wy2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        k6f.c(ish.a(this.e), ggh.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(ggh.a(obj));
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
