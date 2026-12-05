package defpackage;
public final class s06 implements Runnable {
    public final byte a;
    public final u06 b;
    public final boolean c;

    public s06(u06 u06Var, boolean z, byte b) {
        this.a = b;
        this.b = u06Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        u06 u06Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new s06(u06Var, z, (byte) 1));
                return;
            default:
                u06Var.setJoinRequest(z);
                return;
        }
    }
}
