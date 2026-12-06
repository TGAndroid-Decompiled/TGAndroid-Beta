package defpackage;
public final class bq3 implements Runnable {
    public final byte a;
    public final jq3 b;

    public bq3(jq3 jq3Var, byte b) {
        this.a = b;
        this.b = jq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jq3 jq3Var = this.b;
        switch (b) {
            case 0:
                jq3Var.h = true;
                jq3Var.d(null);
                return;
            case 1:
                jq3Var.d(null);
                return;
            case 2:
                jq3Var.d(null);
                return;
            default:
                jq3Var.f(2, "I recorded it this morning on my way to the office.");
                return;
        }
    }
}
