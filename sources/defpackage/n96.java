package defpackage;
public final class n96 implements Runnable {
    public final byte a;
    public final p96 b;
    public final boolean c;

    public n96(p96 p96Var, boolean z, byte b) {
        this.a = b;
        this.b = p96Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        p96 p96Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new n96(p96Var, z, (byte) 1));
                return;
            default:
                p96Var.setJoinRequest(z);
                return;
        }
    }
}
