package defpackage;
public final class qy5 implements Runnable {
    public final byte a;
    public final ry5 b;
    public final boolean c;
    public final boolean d;

    public qy5(ry5 ry5Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = ry5Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        ry5 ry5Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new qy5(ry5Var, z2, z, (byte) 1));
                return;
            default:
                ry5Var.setJoinRequest(z2);
                ry5Var.setJoinToSend(z);
                return;
        }
    }
}
