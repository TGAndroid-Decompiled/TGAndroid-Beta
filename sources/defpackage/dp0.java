package defpackage;
public final class dp0 implements Runnable {
    public final byte a;
    public final sp0 b;

    public dp0(sp0 sp0Var, byte b) {
        this.a = b;
        this.b = sp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                sp0Var.a(null);
                return;
            default:
                cm.f3(new dp0(sp0Var, (byte) 0));
                return;
        }
    }
}
