package defpackage;
public final class j28 implements Runnable {
    public final byte a;
    public final m28 b;

    public j28(m28 m28Var, byte b) {
        this.a = b;
        this.b = m28Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                m28Var.c = null;
                yt8 yt8Var = m28Var.a;
                if (yt8Var != null) {
                    yt8Var.Z();
                    return;
                }
                return;
            default:
                m28Var.b();
                return;
        }
    }
}
