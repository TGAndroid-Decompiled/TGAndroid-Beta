package defpackage;
public final class h42 implements Runnable {
    public final byte a;
    public final j42 b;

    public h42(j42 j42Var, byte b) {
        this.a = b;
        this.b = j42Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j42 j42Var = this.b;
        switch (b) {
            case 0:
                if (j42Var.f != null) {
                    j42Var.w = zzb.k(new StringBuilder("+"), j42Var.f.phone, fc8.g());
                    j42Var.s = j42Var.f;
                    pl.e3(new h42(j42Var, (byte) 1));
                    return;
                }
                return;
            default:
                j42Var.c.l(j42Var.w, false);
                return;
        }
    }
}
