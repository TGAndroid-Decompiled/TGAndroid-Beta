package defpackage;
public final class n08 implements Runnable {
    public final byte a;
    public final i18 b;
    public final fu9 c;

    public n08(i18 i18Var, fu9 fu9Var, byte b) {
        this.a = b;
        this.b = i18Var;
        this.c = fu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fu9 fu9Var = this.c;
        i18 i18Var = this.b;
        switch (b) {
            case 0:
                i18Var.C0(fu9Var, true);
                return;
            default:
                i18Var.B0(fu9Var);
                return;
        }
    }
}
