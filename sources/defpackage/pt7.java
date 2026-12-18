package defpackage;
public final class pt7 implements Runnable {
    public final byte a;
    public final rt7 b;

    public pt7(rt7 rt7Var, byte b) {
        this.a = b;
        this.b = rt7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rt7 rt7Var = this.b;
        switch (b) {
            case 0:
                rt7Var.A();
                return;
            case 1:
                rt7Var.a();
                return;
            default:
                rt7Var.p(true);
                return;
        }
    }
}
