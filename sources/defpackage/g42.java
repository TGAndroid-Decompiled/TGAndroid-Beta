package defpackage;
public final class g42 implements Runnable {
    public final byte a;
    public final i42 b;

    public g42(i42 i42Var, byte b) {
        this.a = b;
        this.b = i42Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i42 i42Var = this.b;
        switch (b) {
            case 0:
                if (i42Var.f != null) {
                    i42Var.w = utb.k(new StringBuilder("+"), i42Var.f.phone, fc8.f());
                    i42Var.s = i42Var.f;
                    ol.d3(new g42(i42Var, (byte) 1));
                    return;
                }
                return;
            default:
                i42Var.c.l(i42Var.w, false);
                return;
        }
    }
}
