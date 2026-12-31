package defpackage;
public final class qr7 implements s26, r26 {
    public final qv0 a;

    public qr7(qv0 qv0Var) {
        this.a = qv0Var;
    }

    @Override
    public final void a(String str) {
        pm.h3(new dr7(this.a, str, (byte) 2));
    }

    @Override
    public final void m(Exception exc) {
        pm.h3(new pt6(this.a, (byte) 29));
    }
}
