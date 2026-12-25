package defpackage;
public final class l35 implements Runnable {
    public final byte a;
    public final o35 b;

    public l35(o35 o35Var, byte b) {
        this.a = b;
        this.b = o35Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o35 o35Var = this.b;
        switch (b) {
            case 0:
                o35Var.dismiss();
                return;
            default:
                o35Var.A0();
                return;
        }
    }
}
