package defpackage;
public final class v9a implements Runnable {
    public final byte a;
    public final a00 b;

    public v9a(a00 a00Var, byte b) {
        this.a = b;
        this.b = a00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a00 a00Var = this.b;
        switch (b) {
            case 0:
                bm.H3(((z8a) a00Var.g2).h);
                return;
            default:
                a00Var.requestFocus();
                return;
        }
    }
}
