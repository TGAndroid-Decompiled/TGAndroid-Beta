package defpackage;
public final class g86 implements Runnable {
    public final byte a;
    public final k86 b;

    public g86(k86 k86Var, byte b) {
        this.a = b;
        this.b = k86Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k86 k86Var = this.b;
        switch (b) {
            case 0:
                k86Var.b();
                return;
            default:
                k86Var.c();
                return;
        }
    }
}
