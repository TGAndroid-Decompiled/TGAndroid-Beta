package defpackage;
public final class ug1 implements Runnable {
    public final byte a;
    public final jh1 b;

    public ug1(jh1 jh1Var, byte b) {
        this.a = b;
        this.b = jh1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jh1 jh1Var = this.b;
        switch (b) {
            case 0:
                jh1Var.i1(false);
                jh1Var.I.f();
                return;
            case 1:
                jh1Var.L0 = Integer.MAX_VALUE;
                jh1Var.q1();
                jh1Var.M0 = null;
                return;
            default:
                jh1Var.h1();
                return;
        }
    }
}
