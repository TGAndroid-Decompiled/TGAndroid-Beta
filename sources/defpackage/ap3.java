package defpackage;
public final class ap3 implements Runnable {
    public final byte a;
    public final ep3 b;
    public final int c;

    public ap3(ep3 ep3Var, int i, byte b) {
        this.a = b;
        this.b = ep3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ep3 ep3Var = this.b;
                ep3Var.postOnAnimation(new ap3(ep3Var, this.c, (byte) 1));
                return;
            default:
                ep3 ep3Var2 = this.b;
                int i = this.c;
                if (ep3Var2.e && !ep3Var2.r && i == ep3Var2.I) {
                    ep3Var2.y = true;
                    ep3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
