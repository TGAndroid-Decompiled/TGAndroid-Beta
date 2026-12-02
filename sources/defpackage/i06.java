package defpackage;
public final class i06 implements Runnable {
    public final byte a;
    public final k06 b;
    public final boolean c;

    public i06(k06 k06Var, boolean z, byte b) {
        this.a = b;
        this.b = k06Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        k06 k06Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new i06(k06Var, z, (byte) 1));
                return;
            default:
                k06Var.setJoinRequest(z);
                return;
        }
    }
}
