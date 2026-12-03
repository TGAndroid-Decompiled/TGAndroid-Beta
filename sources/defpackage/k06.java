package defpackage;
public final class k06 implements Runnable {
    public final byte a;
    public final l06 b;
    public final boolean c;
    public final boolean d;

    public k06(l06 l06Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = l06Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        l06 l06Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new k06(l06Var, z2, z, (byte) 1));
                return;
            default:
                l06Var.setJoinRequest(z2);
                l06Var.setJoinToSend(z);
                return;
        }
    }
}
