package defpackage;
public final class t06 implements Runnable {
    public final byte a;
    public final u06 b;
    public final boolean c;
    public final boolean d;

    public t06(u06 u06Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = u06Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        u06 u06Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new t06(u06Var, z2, z, (byte) 1));
                return;
            default:
                u06Var.setJoinRequest(z2);
                u06Var.setJoinToSend(z);
                return;
        }
    }
}
