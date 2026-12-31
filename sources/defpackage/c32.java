package defpackage;
public final class c32 implements Runnable {
    public final byte a;
    public final e32 b;

    public c32(e32 e32Var, byte b) {
        this.a = b;
        this.b = e32Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e32 e32Var = this.b;
        switch (b) {
            case 0:
                if (e32Var.f != null) {
                    e32Var.w = loa.m(new StringBuilder("+"), e32Var.f.phone, oc8.g());
                    e32Var.s = e32Var.f;
                    pm.h3(new c32(e32Var, (byte) 1));
                    return;
                }
                return;
            default:
                e32Var.c.l(e32Var.w, false);
                return;
        }
    }
}
