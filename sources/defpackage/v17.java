package defpackage;
public final class v17 implements Runnable {
    public final byte a;
    public final m27 b;

    public v17(m27 m27Var, byte b) {
        this.a = b;
        this.b = m27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                m27Var.m0(new v17(m27Var, (byte) 1));
                return;
            default:
                m27Var.p0();
                return;
        }
    }
}
