package defpackage;
public final class eo0 implements Runnable {
    public final byte a;
    public final to0 b;

    public eo0(to0 to0Var, byte b) {
        this.a = b;
        this.b = to0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        to0 to0Var = this.b;
        switch (b) {
            case 0:
                to0Var.a(null);
                return;
            default:
                hm.c3(new eo0(to0Var, (byte) 0));
                return;
        }
    }
}
