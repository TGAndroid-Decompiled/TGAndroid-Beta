package defpackage;
public final class o96 implements Runnable {
    public final byte a;
    public final p96 b;
    public final boolean c;
    public final boolean d;

    public o96(p96 p96Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = p96Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        p96 p96Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new o96(p96Var, z2, z, (byte) 1));
                return;
            default:
                p96Var.setJoinRequest(z2);
                p96Var.setJoinToSend(z);
                return;
        }
    }
}
