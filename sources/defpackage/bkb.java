package defpackage;
public final class bkb implements Runnable {
    public final byte a;
    public final t16 b;

    public bkb(t16 t16Var, byte b) {
        this.a = b;
        this.b = t16Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t16 t16Var = this.b;
        switch (b) {
            case 0:
                t16Var.b();
                return;
            default:
                t16Var.b();
                return;
        }
    }
}
