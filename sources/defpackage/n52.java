package defpackage;
public final class n52 implements Runnable {
    public final byte a;
    public final p52 b;

    public n52(p52 p52Var, byte b) {
        this.a = b;
        this.b = p52Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                if (p52Var.f != null) {
                    p52Var.w = cyb.i(new StringBuilder("+"), p52Var.f.phone, om8.g());
                    p52Var.s = p52Var.f;
                    cm.f3(new n52(p52Var, (byte) 1));
                    return;
                }
                return;
            default:
                p52Var.c.l(p52Var.w, false);
                return;
        }
    }
}
