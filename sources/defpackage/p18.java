package defpackage;
public final class p18 implements Runnable {
    public final byte a;
    public final s18 b;

    public p18(s18 s18Var, byte b) {
        this.a = b;
        this.b = s18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s18 s18Var = this.b;
        switch (b) {
            case 0:
                s18Var.c = null;
                fc9 fc9Var = s18Var.a;
                if (fc9Var != null) {
                    fc9Var.f0();
                    return;
                }
                return;
            default:
                s18Var.b();
                return;
        }
    }
}
