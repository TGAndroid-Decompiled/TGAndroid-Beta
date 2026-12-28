package defpackage;
public final class fv8 implements Runnable {
    public final byte a;
    public final kv8 b;

    public fv8(kv8 kv8Var, byte b) {
        this.a = b;
        this.b = kv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kv8 kv8Var = this.b;
        switch (b) {
            case 0:
                wl2 wl2Var = kv8Var.h;
                if (wl2Var != null) {
                    wl2Var.close();
                    return;
                }
                return;
            default:
                kv8Var.a();
                return;
        }
    }
}
