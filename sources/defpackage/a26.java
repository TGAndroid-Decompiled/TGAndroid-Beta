package defpackage;
public final class a26 implements Runnable {
    public final byte a;
    public final b26 b;
    public final boolean c;
    public final boolean d;

    public a26(b26 b26Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = b26Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        b26 b26Var = this.b;
        switch (b) {
            case 0:
                am.f3(new a26(b26Var, z2, z, (byte) 1));
                return;
            default:
                b26Var.setJoinRequest(z2);
                b26Var.setJoinToSend(z);
                return;
        }
    }
}
