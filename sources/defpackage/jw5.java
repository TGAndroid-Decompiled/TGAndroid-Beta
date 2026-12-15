package defpackage;
public final class jw5 implements Runnable {
    public final byte a;
    public final lw5 b;
    public final aa8 c;

    public jw5(lw5 lw5Var, aa8 aa8Var, byte b) {
        this.a = b;
        this.b = lw5Var;
        this.c = aa8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aa8 aa8Var = this.c;
        lw5 lw5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new jw5(lw5Var, aa8Var, (byte) 1));
                return;
            default:
                lw5Var.i = aa8Var.a;
                return;
        }
    }
}
