package defpackage;
public final class j06 implements Runnable {
    public final byte a;
    public final l06 b;
    public final boolean c;

    public j06(l06 l06Var, boolean z, byte b) {
        this.a = b;
        this.b = l06Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        l06 l06Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new j06(l06Var, z, (byte) 1));
                return;
            default:
                l06Var.setJoinRequest(z);
                return;
        }
    }
}
