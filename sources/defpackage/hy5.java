package defpackage;
public final class hy5 implements Runnable {
    public final byte a;
    public final jy5 b;
    public final boolean c;

    public hy5(jy5 jy5Var, boolean z, byte b) {
        this.a = b;
        this.b = jy5Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        jy5 jy5Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new hy5(jy5Var, z, (byte) 1));
                return;
            default:
                jy5Var.setJoinRequest(z);
                return;
        }
    }
}
