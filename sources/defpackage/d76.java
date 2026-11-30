package defpackage;
public final class d76 implements Runnable {
    public final byte a;
    public final h76 b;

    public d76(h76 h76Var, byte b) {
        this.a = b;
        this.b = h76Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h76 h76Var = this.b;
        switch (b) {
            case 0:
                h76Var.b();
                return;
            default:
                h76Var.c();
                return;
        }
    }
}
