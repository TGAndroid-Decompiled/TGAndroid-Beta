package defpackage;
public final class fm3 implements Runnable {
    public final byte a;
    public final jm3 b;
    public final int c;

    public fm3(jm3 jm3Var, int i, byte b) {
        this.a = b;
        this.b = jm3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                jm3 jm3Var = this.b;
                jm3Var.postOnAnimation(new fm3(jm3Var, this.c, (byte) 1));
                return;
            default:
                jm3 jm3Var2 = this.b;
                int i = this.c;
                if (jm3Var2.e && !jm3Var2.r && i == jm3Var2.F) {
                    jm3Var2.y = true;
                    jm3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
