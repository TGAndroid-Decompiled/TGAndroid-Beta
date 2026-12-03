package defpackage;
public final class h06 implements Runnable {
    public final byte a;
    public final j06 b;
    public final boolean c;

    public h06(j06 j06Var, boolean z, byte b) {
        this.a = b;
        this.b = j06Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        j06 j06Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new h06(j06Var, z, (byte) 1));
                return;
            default:
                j06Var.setJoinRequest(z);
                return;
        }
    }
}
