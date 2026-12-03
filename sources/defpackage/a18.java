package defpackage;
public final class a18 implements Runnable {
    public final byte a;
    public final rgb b;

    public a18(rgb rgbVar, byte b) {
        this.a = b;
        this.b = rgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rgb rgbVar = this.b;
        switch (b) {
            case 0:
                q18 q18Var = rgbVar.i2;
                if (q18Var != null) {
                    q18Var.D0();
                    return;
                }
                return;
            default:
                rgbVar.y2.q1.setVisibility(8);
                return;
        }
    }
}
