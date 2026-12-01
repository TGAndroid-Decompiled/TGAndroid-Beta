package defpackage;
public final class oz5 implements Runnable {
    public final byte a;
    public final pz5 b;
    public final boolean c;
    public final boolean d;

    public oz5(pz5 pz5Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = pz5Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        pz5 pz5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new oz5(pz5Var, z2, z, (byte) 1));
                return;
            default:
                pz5Var.setJoinRequest(z2);
                pz5Var.setJoinToSend(z);
                return;
        }
    }
}
