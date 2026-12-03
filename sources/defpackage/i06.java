package defpackage;
public final class i06 implements Runnable {
    public final byte a;
    public final j06 b;
    public final boolean c;
    public final boolean d;

    public i06(j06 j06Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = j06Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        j06 j06Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new i06(j06Var, z2, z, (byte) 1));
                return;
            default:
                j06Var.setJoinRequest(z2);
                j06Var.setJoinToSend(z);
                return;
        }
    }
}
