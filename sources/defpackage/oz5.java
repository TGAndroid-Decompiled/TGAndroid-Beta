package defpackage;
public final class oz5 implements Runnable {
    public final byte a;
    public final qz5 b;
    public final boolean c;

    public oz5(qz5 qz5Var, boolean z, byte b) {
        this.a = b;
        this.b = qz5Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        qz5 qz5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new oz5(qz5Var, z, (byte) 1));
                return;
            default:
                qz5Var.setJoinRequest(z);
                return;
        }
    }
}
