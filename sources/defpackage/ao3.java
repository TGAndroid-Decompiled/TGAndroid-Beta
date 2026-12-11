package defpackage;
public final class ao3 implements Runnable {
    public final byte a;
    public final eo3 b;
    public final int c;

    public ao3(eo3 eo3Var, int i, byte b) {
        this.a = b;
        this.b = eo3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                eo3 eo3Var = this.b;
                eo3Var.postOnAnimation(new ao3(eo3Var, this.c, (byte) 1));
                return;
            default:
                eo3 eo3Var2 = this.b;
                int i = this.c;
                if (eo3Var2.e && !eo3Var2.r && i == eo3Var2.F) {
                    eo3Var2.y = true;
                    eo3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
