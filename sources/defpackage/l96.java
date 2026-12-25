package defpackage;
public final class l96 implements Runnable {
    public final byte a;
    public final m96 b;
    public final boolean c;
    public final boolean d;

    public l96(m96 m96Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = m96Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        m96 m96Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new l96(m96Var, z2, z, (byte) 1));
                return;
            default:
                m96Var.setJoinRequest(z2);
                m96Var.setJoinToSend(z);
                return;
        }
    }
}
