package defpackage;
public final class hv4 implements Runnable {
    public final byte a;
    public final kv4 b;

    public hv4(kv4 kv4Var, byte b) {
        this.a = b;
        this.b = kv4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kv4 kv4Var = this.b;
        switch (b) {
            case 0:
                kv4Var.dismiss();
                return;
            default:
                kv4Var.F0();
                return;
        }
    }
}
