package defpackage;
public final class py5 implements Runnable {
    public final byte a;
    public final ry5 b;
    public final boolean c;

    public py5(ry5 ry5Var, boolean z, byte b) {
        this.a = b;
        this.b = ry5Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ry5 ry5Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new py5(ry5Var, z, (byte) 1));
                return;
            default:
                ry5Var.setJoinRequest(z);
                return;
        }
    }
}
