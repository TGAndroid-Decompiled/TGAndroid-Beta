package defpackage;
public class g2a extends c2 implements d03 {
    public final gz2 e;

    public g2a(gz2 gz2Var, tz2 tz2Var) {
        super(tz2Var, true);
        this.e = gz2Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        hgc.c(ize.a(this.e), z7e.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(z7e.a(obj));
    }

    @Override
    public final d03 getCallerFrame() {
        gz2 gz2Var = this.e;
        if (gz2Var instanceof d03) {
            return (d03) gz2Var;
        }
        return null;
    }
}
