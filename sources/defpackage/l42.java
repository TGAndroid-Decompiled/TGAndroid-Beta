package defpackage;
public final class l42 implements Runnable {
    public final byte a;
    public final n42 b;

    public l42(n42 n42Var, byte b) {
        this.a = b;
        this.b = n42Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n42 n42Var = this.b;
        switch (b) {
            case 0:
                if (n42Var.f != null) {
                    n42Var.w = n4c.k(new StringBuilder("+"), n42Var.f.phone, yf8.g());
                    n42Var.s = n42Var.f;
                    bm.f3(new l42(n42Var, (byte) 1));
                    return;
                }
                return;
            default:
                n42Var.c.l(n42Var.w, false);
                return;
        }
    }
}
