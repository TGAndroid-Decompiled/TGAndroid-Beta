package defpackage;
public final class nm8 implements Runnable {
    public final byte a;
    public final wm8 b;

    public nm8(wm8 wm8Var, boolean z) {
        this.a = (byte) 0;
        this.b = wm8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wm8 wm8Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new nm8(wm8Var, (byte) 3));
                yc2 yc2Var = wm8Var.M;
                if (yc2Var != null) {
                    yc2Var.setVisibility(0);
                    yc2 yc2Var2 = wm8Var.M;
                    yc2Var2.d6 = null;
                    yc2Var2.invalidate();
                }
                hu1 hu1Var = wm8Var.f0;
                if (hu1Var != null) {
                    gl.d3(hu1Var);
                    wm8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                wm8Var.b(false);
                return;
            case 2:
                wm8Var.b(false);
                return;
            default:
                wm8Var.c();
                return;
        }
    }

    public nm8(wm8 wm8Var, byte b) {
        this.a = b;
        this.b = wm8Var;
    }
}
