package defpackage;
public final class oo3 implements Runnable {
    public final byte a;
    public final so3 b;
    public final int c;

    public oo3(so3 so3Var, int i, byte b) {
        this.a = b;
        this.b = so3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                so3 so3Var = this.b;
                so3Var.postOnAnimation(new oo3(so3Var, this.c, (byte) 1));
                return;
            default:
                so3 so3Var2 = this.b;
                int i = this.c;
                if (so3Var2.e && !so3Var2.r && i == so3Var2.F) {
                    so3Var2.y = true;
                    so3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
