package defpackage;
public final class im6 implements Runnable {
    public final byte a;
    public final qm6 b;
    public final int c;

    public im6(qm6 qm6Var, int i, byte b) {
        this.a = b;
        this.b = qm6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qm6 qm6Var = this.b;
        switch (b) {
            case 0:
                am.f3(new im6(qm6Var, i, (byte) 1));
                return;
            case 1:
                qm6Var.z(i);
                return;
            default:
                qm6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
