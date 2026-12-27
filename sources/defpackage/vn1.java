package defpackage;
public final class vn1 implements Runnable {
    public final byte a;
    public final zn1 b;

    public vn1(zn1 zn1Var, byte b) {
        this.a = b;
        this.b = zn1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zn1 zn1Var = this.b;
        switch (b) {
            case 0:
                wn1 wn1Var = zn1Var.o0;
                if (wn1Var != null) {
                    wn1Var.x0(zn1Var);
                    return;
                }
                return;
            default:
                zn1Var.requestLayout();
                return;
        }
    }
}
