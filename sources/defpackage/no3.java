package defpackage;
public final class no3 implements Runnable {
    public final byte a;
    public final ro3 b;
    public final int c;

    public no3(ro3 ro3Var, int i, byte b) {
        this.a = b;
        this.b = ro3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ro3 ro3Var = this.b;
                ro3Var.postOnAnimation(new no3(ro3Var, this.c, (byte) 1));
                return;
            default:
                ro3 ro3Var2 = this.b;
                int i = this.c;
                if (ro3Var2.e && !ro3Var2.r && i == ro3Var2.F) {
                    ro3Var2.y = true;
                    ro3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
