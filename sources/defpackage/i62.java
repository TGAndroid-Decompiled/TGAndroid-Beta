package defpackage;
public final class i62 implements Runnable {
    public final byte a;
    public final k62 b;

    public i62(k62 k62Var, byte b) {
        this.a = b;
        this.b = k62Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k62 k62Var = this.b;
        switch (b) {
            case 0:
                if (k62Var.f != null) {
                    k62Var.w = bxb.k(new StringBuilder("+"), k62Var.f.phone, an8.g());
                    k62Var.s = k62Var.f;
                    cn.g3(new i62(k62Var, (byte) 1));
                    return;
                }
                return;
            default:
                k62Var.c.l(k62Var.w, false);
                return;
        }
    }
}
