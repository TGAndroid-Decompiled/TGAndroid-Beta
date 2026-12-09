package defpackage;
public final class ai4 implements Runnable {
    public final byte a;
    public final zi4 b;

    public ai4(zi4 zi4Var, byte b) {
        this.a = b;
        this.b = zi4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zi4 zi4Var = this.b;
        switch (b) {
            case 0:
                zi4Var.p0();
                return;
            default:
                zi4Var.o0();
                return;
        }
    }
}
