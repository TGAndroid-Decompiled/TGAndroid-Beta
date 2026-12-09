package defpackage;
public final class r37 implements Runnable {
    public final byte a;
    public final i47 b;

    public r37(i47 i47Var, byte b) {
        this.a = b;
        this.b = i47Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                i47Var.m0(new r37(i47Var, (byte) 1));
                return;
            default:
                i47Var.p0();
                return;
        }
    }
}
