package defpackage;
public final class cr3 implements Runnable {
    public final byte a;
    public final gr3 b;
    public final int c;

    public cr3(gr3 gr3Var, int i, byte b) {
        this.a = b;
        this.b = gr3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gr3 gr3Var = this.b;
                gr3Var.postOnAnimation(new cr3(gr3Var, this.c, (byte) 1));
                return;
            default:
                gr3 gr3Var2 = this.b;
                int i = this.c;
                if (gr3Var2.e && !gr3Var2.r && i == gr3Var2.I) {
                    gr3Var2.y = true;
                    gr3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
