package defpackage;
public final class f42 implements Runnable {
    public final byte a;
    public final h42 b;

    public f42(h42 h42Var, byte b) {
        this.a = b;
        this.b = h42Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h42 h42Var = this.b;
        switch (b) {
            case 0:
                if (h42Var.f != null) {
                    h42Var.w = emb.l(new StringBuilder("+"), h42Var.f.phone, sf8.g());
                    h42Var.s = h42Var.f;
                    nm.h3(new f42(h42Var, (byte) 1));
                    return;
                }
                return;
            default:
                h42Var.c.l(h42Var.w, false);
                return;
        }
    }
}
