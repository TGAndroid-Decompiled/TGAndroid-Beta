package defpackage;
public final class ns7 implements l36, k36 {
    public final jv0 a;

    public ns7(jv0 jv0Var) {
        this.a = jv0Var;
    }

    @Override
    public final void a(String str) {
        pl.e3(new mj7(this.a, str, (byte) 15));
    }

    @Override
    public final void l(Exception exc) {
        pl.e3(new ob7(this.a, (byte) 17));
    }
}
