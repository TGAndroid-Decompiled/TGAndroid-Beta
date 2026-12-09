package defpackage;
public final class p42 implements Runnable {
    public final byte a;
    public final r42 b;

    public p42(r42 r42Var, byte b) {
        this.a = b;
        this.b = r42Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r42 r42Var = this.b;
        switch (b) {
            case 0:
                if (r42Var.f != null) {
                    r42Var.w = kwb.k(new StringBuilder("+"), r42Var.f.phone, ze8.g());
                    r42Var.s = r42Var.f;
                    bm.f3(new p42(r42Var, (byte) 1));
                    return;
                }
                return;
            default:
                r42Var.c.l(r42Var.w, false);
                return;
        }
    }
}
