package defpackage;
public final class nz5 implements Runnable {
    public final byte a;
    public final pz5 b;
    public final boolean c;

    public nz5(pz5 pz5Var, boolean z, byte b) {
        this.a = b;
        this.b = pz5Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        pz5 pz5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new nz5(pz5Var, z, (byte) 1));
                return;
            default:
                pz5Var.setJoinRequest(z);
                return;
        }
    }
}
