package defpackage;
public final class l00 implements Runnable {
    public final byte a;
    public final v00 b;

    public l00(v00 v00Var, byte b) {
        this.a = b;
        this.b = v00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v00 v00Var = this.b;
        switch (b) {
            case 0:
                v00Var.onBackPressed();
                return;
            default:
                v00Var.V0();
                return;
        }
    }
}
