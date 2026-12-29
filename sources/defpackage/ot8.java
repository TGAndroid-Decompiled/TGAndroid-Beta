package defpackage;
public final class ot8 implements Runnable {
    public final byte a;
    public final rt8 b;

    public ot8(rt8 rt8Var, byte b) {
        this.a = b;
        this.b = rt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rt8 rt8Var = this.b;
        switch (b) {
            case 0:
                rt8Var.a(true);
                return;
            default:
                rt8Var.d();
                return;
        }
    }
}
