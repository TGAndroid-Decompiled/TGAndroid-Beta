package defpackage;
public final class os8 implements Runnable {
    public final byte a;
    public final ws8 b;

    public os8(ws8 ws8Var, boolean z) {
        this.a = (byte) 0;
        this.b = ws8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ws8 ws8Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new os8(ws8Var, (byte) 3));
                yd2 yd2Var = ws8Var.M;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    yd2 yd2Var2 = ws8Var.M;
                    yd2Var2.g6 = null;
                    yd2Var2.invalidate();
                }
                su1 su1Var = ws8Var.f0;
                if (su1Var != null) {
                    bm.g3(su1Var);
                    ws8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                ws8Var.b(false);
                return;
            case 2:
                ws8Var.b(false);
                return;
            default:
                ws8Var.c();
                return;
        }
    }

    public os8(ws8 ws8Var, byte b) {
        this.a = b;
        this.b = ws8Var;
    }
}
