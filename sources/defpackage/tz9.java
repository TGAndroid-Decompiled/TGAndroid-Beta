package defpackage;
public class tz9 extends c2 implements uz2 {
    public final xy2 e;

    public tz9(xy2 xy2Var, kz2 kz2Var) {
        super(kz2Var, true);
        this.e = xy2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        rdc.c(qwe.a(this.e), l5e.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(l5e.a(obj));
    }

    @Override
    public final uz2 getCallerFrame() {
        xy2 xy2Var = this.e;
        if (xy2Var instanceof uz2) {
            return (uz2) xy2Var;
        }
        return null;
    }
}
