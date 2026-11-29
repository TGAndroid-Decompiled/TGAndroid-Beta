package defpackage;
public final class iy5 implements Runnable {
    public final byte a;
    public final jy5 b;
    public final boolean c;
    public final boolean d;

    public iy5(jy5 jy5Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = jy5Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        jy5 jy5Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new iy5(jy5Var, z2, z, (byte) 1));
                return;
            default:
                jy5Var.setJoinRequest(z2);
                jy5Var.setJoinToSend(z);
                return;
        }
    }
}
