package defpackage;
public final class d62 implements Runnable {
    public final byte a;
    public final f62 b;

    public d62(f62 f62Var, byte b) {
        this.a = b;
        this.b = f62Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f62 f62Var = this.b;
        switch (b) {
            case 0:
                if (f62Var.f != null) {
                    f62Var.w = ayb.k(new StringBuilder("+"), f62Var.f.phone, wn8.g());
                    f62Var.s = f62Var.f;
                    an.h3(new d62(f62Var, (byte) 1));
                    return;
                }
                return;
            default:
                f62Var.c.l(f62Var.w, false);
                return;
        }
    }
}
