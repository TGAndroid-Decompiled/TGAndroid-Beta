package defpackage;
public final class ru7 implements b66, a66 {
    public final bw0 a;

    public ru7(bw0 bw0Var) {
        this.a = bw0Var;
    }

    @Override
    public final void a(String str) {
        nm.h3(new yj7(this.a, str, (byte) 29));
    }

    @Override
    public final void o(Exception exc) {
        nm.h3(new su7(this.a, (byte) 1));
    }
}
