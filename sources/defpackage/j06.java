package defpackage;
public final class j06 implements Runnable {
    public final byte a;
    public final k06 b;
    public final boolean c;
    public final boolean d;

    public j06(k06 k06Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = k06Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        k06 k06Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new j06(k06Var, z2, z, (byte) 1));
                return;
            default:
                k06Var.setJoinRequest(z2);
                k06Var.setJoinToSend(z);
                return;
        }
    }
}
