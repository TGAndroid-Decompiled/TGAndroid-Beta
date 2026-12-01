package defpackage;
public final class k08 implements Runnable {
    public final byte a;
    public final yfb b;

    public k08(yfb yfbVar, byte b) {
        this.a = b;
        this.b = yfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yfb yfbVar = this.b;
        switch (b) {
            case 0:
                a18 a18Var = yfbVar.e2;
                if (a18Var != null) {
                    a18Var.D0();
                    return;
                }
                return;
            default:
                yfbVar.u2.q1.setVisibility(8);
                return;
        }
    }
}
