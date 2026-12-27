package defpackage;
public final class gu6 implements Runnable {
    public final byte a;
    public final eq3 b;

    public gu6(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                an.h3(new gu6(eq3Var, (byte) 1));
                return;
            default:
                eq3Var.a("CANCELLED");
                return;
        }
    }
}
