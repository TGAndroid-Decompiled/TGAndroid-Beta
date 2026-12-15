package defpackage;
public final class v26 implements Runnable {
    public final byte a;
    public final x26 b;
    public final boolean c;

    public v26(x26 x26Var, boolean z, byte b) {
        this.a = b;
        this.b = x26Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        x26 x26Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new v26(x26Var, z, (byte) 1));
                return;
            default:
                x26Var.setJoinRequest(z);
                return;
        }
    }
}
