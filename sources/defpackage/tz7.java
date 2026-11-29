package defpackage;
public final class tz7 implements Runnable {
    public final byte a;
    public final wz7 b;

    public tz7(wz7 wz7Var, byte b) {
        this.a = b;
        this.b = wz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wz7 wz7Var = this.b;
        switch (b) {
            case 0:
                wz7Var.c = null;
                dr8 dr8Var = wz7Var.a;
                if (dr8Var != null) {
                    dr8Var.a0();
                    return;
                }
                return;
            default:
                wz7Var.b();
                return;
        }
    }
}
