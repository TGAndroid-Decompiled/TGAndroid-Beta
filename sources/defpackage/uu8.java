package defpackage;
public final class uu8 implements Runnable {
    public final byte a;
    public final zu8 b;

    public uu8(zu8 zu8Var, byte b) {
        this.a = b;
        this.b = zu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zu8 zu8Var = this.b;
        switch (b) {
            case 0:
                cm2 cm2Var = zu8Var.h;
                if (cm2Var != null) {
                    cm2Var.close();
                    return;
                }
                return;
            default:
                zu8Var.a();
                return;
        }
    }
}
