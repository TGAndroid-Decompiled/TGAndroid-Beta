package defpackage;
public final class sn3 implements Runnable {
    public final byte a;
    public final wn3 b;
    public final int c;

    public sn3(wn3 wn3Var, int i, byte b) {
        this.a = b;
        this.b = wn3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wn3 wn3Var = this.b;
                wn3Var.postOnAnimation(new sn3(wn3Var, this.c, (byte) 1));
                return;
            default:
                wn3 wn3Var2 = this.b;
                int i = this.c;
                if (wn3Var2.e && !wn3Var2.r && i == wn3Var2.F) {
                    wn3Var2.y = true;
                    wn3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
