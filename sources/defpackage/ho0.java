package defpackage;
public final class ho0 implements Runnable {
    public final byte a;
    public final wo0 b;

    public ho0(wo0 wo0Var, byte b) {
        this.a = b;
        this.b = wo0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wo0 wo0Var = this.b;
        switch (b) {
            case 0:
                wo0Var.a(null);
                return;
            default:
                ul.e3(new ho0(wo0Var, (byte) 0));
                return;
        }
    }
}
