package defpackage;
public final class qm8 implements Runnable {
    public final byte a;
    public final zm8 b;

    public qm8(zm8 zm8Var, boolean z) {
        this.a = (byte) 0;
        this.b = zm8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zm8 zm8Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new qm8(zm8Var, (byte) 3));
                yc2 yc2Var = zm8Var.M;
                if (yc2Var != null) {
                    yc2Var.setVisibility(0);
                    yc2 yc2Var2 = zm8Var.M;
                    yc2Var2.d6 = null;
                    yc2Var2.invalidate();
                }
                hu1 hu1Var = zm8Var.f0;
                if (hu1Var != null) {
                    gl.d3(hu1Var);
                    zm8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                zm8Var.b(false);
                return;
            case 2:
                zm8Var.b(false);
                return;
            default:
                zm8Var.c();
                return;
        }
    }

    public qm8(zm8 zm8Var, byte b) {
        this.a = b;
        this.b = zm8Var;
    }
}
