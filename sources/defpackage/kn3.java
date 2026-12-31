package defpackage;
public final class kn3 implements Runnable {
    public final byte a;
    public final on3 b;
    public final int c;

    public kn3(on3 on3Var, int i, byte b) {
        this.a = b;
        this.b = on3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                on3 on3Var = this.b;
                on3Var.postOnAnimation(new kn3(on3Var, this.c, (byte) 1));
                return;
            default:
                on3 on3Var2 = this.b;
                int i = this.c;
                if (on3Var2.e && !on3Var2.r && i == on3Var2.I) {
                    on3Var2.y = true;
                    on3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
