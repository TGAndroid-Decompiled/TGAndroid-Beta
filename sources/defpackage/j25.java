package defpackage;
public final class j25 implements Runnable {
    public final byte a;
    public final m25 b;

    public j25(m25 m25Var, byte b) {
        this.a = b;
        this.b = m25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m25 m25Var = this.b;
        switch (b) {
            case 0:
                m25Var.dismiss();
                return;
            default:
                m25Var.y0();
                return;
        }
    }
}
