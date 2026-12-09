package defpackage;
public final class c26 implements Runnable {
    public final byte a;
    public final d26 b;
    public final boolean c;
    public final boolean d;

    public c26(d26 d26Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = d26Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        d26 d26Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new c26(d26Var, z2, z, (byte) 1));
                return;
            default:
                d26Var.setJoinRequest(z2);
                d26Var.setJoinToSend(z);
                return;
        }
    }
}
