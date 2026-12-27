package defpackage;
public final class kc1 implements Runnable {
    public final byte a;
    public final mc1 b;

    public kc1(mc1 mc1Var, byte b) {
        this.a = b;
        this.b = mc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mc1 mc1Var = this.b;
        switch (b) {
            case 0:
                mc1Var.x = false;
                mc1Var.c();
                return;
            default:
                mc1Var.a.setVisibility(4);
                return;
        }
    }
}
