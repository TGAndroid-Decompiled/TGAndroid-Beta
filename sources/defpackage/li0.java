package defpackage;
public final class li0 implements Runnable {
    public final byte a;
    public final ni0 b;

    public li0(ni0 ni0Var, byte b) {
        this.a = b;
        this.b = ni0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ni0 ni0Var = this.b;
        switch (b) {
            case 0:
                ni0Var.a(null, false);
                return;
            default:
                ni0Var.b(true);
                return;
        }
    }
}
