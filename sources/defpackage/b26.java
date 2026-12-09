package defpackage;
public final class b26 implements Runnable {
    public final byte a;
    public final d26 b;
    public final boolean c;

    public b26(d26 d26Var, boolean z, byte b) {
        this.a = b;
        this.b = d26Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        d26 d26Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new b26(d26Var, z, (byte) 1));
                return;
            default:
                d26Var.setJoinRequest(z);
                return;
        }
    }
}
