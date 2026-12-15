package defpackage;
public final class as8 implements Runnable {
    public final byte a;
    public final ds8 b;

    public as8(ds8 ds8Var, byte b) {
        this.a = b;
        this.b = ds8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ds8 ds8Var = this.b;
        switch (b) {
            case 0:
                ds8Var.a(true);
                return;
            default:
                ds8Var.d();
                return;
        }
    }
}
