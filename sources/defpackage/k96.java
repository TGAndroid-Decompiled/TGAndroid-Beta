package defpackage;
public final class k96 implements Runnable {
    public final byte a;
    public final m96 b;
    public final boolean c;

    public k96(m96 m96Var, boolean z, byte b) {
        this.a = b;
        this.b = m96Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        m96 m96Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new k96(m96Var, z, (byte) 1));
                return;
            default:
                m96Var.setJoinRequest(z);
                return;
        }
    }
}
