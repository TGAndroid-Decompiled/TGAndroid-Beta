package defpackage;
public final class pz5 implements Runnable {
    public final byte a;
    public final qz5 b;
    public final boolean c;
    public final boolean d;

    public pz5(qz5 qz5Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = qz5Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        qz5 qz5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new pz5(qz5Var, z2, z, (byte) 1));
                return;
            default:
                qz5Var.setJoinRequest(z2);
                qz5Var.setJoinToSend(z);
                return;
        }
    }
}
