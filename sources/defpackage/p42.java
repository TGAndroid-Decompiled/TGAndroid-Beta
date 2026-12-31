package defpackage;
public final class p42 implements Runnable {
    public final byte a;
    public final x42 b;
    public final gn5 c;

    public p42(x42 x42Var, gn5 gn5Var, byte b) {
        this.a = b;
        this.b = x42Var;
        this.c = gn5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gn5 gn5Var = this.c;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((hm2) gn5Var).B();
                } catch (Exception unused) {
                }
                pm.h3(new p42(x42Var, gn5Var, (byte) 1));
                return;
            default:
                x42Var.i0(gn5Var);
                return;
        }
    }
}
