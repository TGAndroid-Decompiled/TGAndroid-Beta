package defpackage;
public final class rm8 implements Runnable {
    public final byte a;
    public final an8 b;

    public rm8(an8 an8Var, boolean z) {
        this.a = (byte) 0;
        this.b = an8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        an8 an8Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new rm8(an8Var, (byte) 3));
                yc2 yc2Var = an8Var.M;
                if (yc2Var != null) {
                    yc2Var.setVisibility(0);
                    yc2 yc2Var2 = an8Var.M;
                    yc2Var2.d6 = null;
                    yc2Var2.invalidate();
                }
                hu1 hu1Var = an8Var.f0;
                if (hu1Var != null) {
                    gl.d3(hu1Var);
                    an8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                an8Var.b(false);
                return;
            case 2:
                an8Var.b(false);
                return;
            default:
                an8Var.c();
                return;
        }
    }

    public rm8(an8 an8Var, byte b) {
        this.a = b;
        this.b = an8Var;
    }
}
