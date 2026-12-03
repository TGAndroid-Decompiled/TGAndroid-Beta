package defpackage;
public final class l97 implements Runnable {
    public final byte a;
    public final m97 b;

    public l97(m97 m97Var, byte b) {
        this.a = b;
        this.b = m97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m97 m97Var = this.b;
        switch (b) {
            case 0:
                if (m97Var.W != -1) {
                    es7.f(m97Var.Y.d0.x).j(m97Var.W);
                    m97Var.W = -1;
                    return;
                }
                return;
            case 1:
                m97Var.Y.i();
                return;
            default:
                if (m97Var.W != -1) {
                    es7.f(m97Var.Y.d0.x).j(m97Var.W);
                    m97Var.W = -1;
                    return;
                }
                return;
        }
    }
}
