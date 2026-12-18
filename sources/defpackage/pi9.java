package defpackage;
public final class pi9 implements Runnable {
    public final byte a;
    public final iq0 b;
    public final ei9 c;

    public pi9(iq0 iq0Var, ei9 ei9Var, byte b) {
        this.a = b;
        this.b = iq0Var;
        this.c = ei9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ei9 ei9Var = this.c;
        iq0 iq0Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new pi9(iq0Var, ei9Var, (byte) 1));
                return;
            default:
                iq0Var.removeView(ei9Var);
                return;
        }
    }
}
