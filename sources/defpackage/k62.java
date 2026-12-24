package defpackage;
public final class k62 implements Runnable {
    public final byte a;
    public final m62 b;

    public k62(m62 m62Var, byte b) {
        this.a = b;
        this.b = m62Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m62 m62Var = this.b;
        switch (b) {
            case 0:
                if (m62Var.f != null) {
                    m62Var.w = xyb.j(new StringBuilder("+"), m62Var.f.phone, ao8.g());
                    m62Var.s = m62Var.f;
                    cn.g3(new k62(m62Var, (byte) 1));
                    return;
                }
                return;
            default:
                m62Var.c.l(m62Var.w, false);
                return;
        }
    }
}
