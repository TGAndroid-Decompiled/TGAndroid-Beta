package defpackage;
public final class sq8 implements Runnable {
    public final byte a;
    public final ar8 b;

    public sq8(ar8 ar8Var, boolean z) {
        this.a = (byte) 0;
        this.b = ar8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ar8 ar8Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new sq8(ar8Var, (byte) 3));
                yd2 yd2Var = ar8Var.M;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    yd2 yd2Var2 = ar8Var.M;
                    yd2Var2.g6 = null;
                    yd2Var2.invalidate();
                }
                zu1 zu1Var = ar8Var.f0;
                if (zu1Var != null) {
                    bm.f3(zu1Var);
                    ar8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                ar8Var.b(false);
                return;
            case 2:
                ar8Var.b(false);
                return;
            default:
                ar8Var.c();
                return;
        }
    }

    public sq8(ar8 ar8Var, byte b) {
        this.a = b;
        this.b = ar8Var;
    }
}
