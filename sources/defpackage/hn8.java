package defpackage;
public final class hn8 implements Runnable {
    public final byte a;
    public final pn8 b;

    public hn8(pn8 pn8Var, boolean z) {
        this.a = (byte) 0;
        this.b = pn8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pn8 pn8Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new hn8(pn8Var, (byte) 3));
                ld2 ld2Var = pn8Var.M;
                if (ld2Var != null) {
                    ld2Var.setVisibility(0);
                    ld2 ld2Var2 = pn8Var.M;
                    ld2Var2.g6 = null;
                    ld2Var2.invalidate();
                }
                uu1 uu1Var = pn8Var.f0;
                if (uu1Var != null) {
                    ol.d3(uu1Var);
                    pn8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                pn8Var.b(false);
                return;
            case 2:
                pn8Var.b(false);
                return;
            default:
                pn8Var.c();
                return;
        }
    }

    public hn8(pn8 pn8Var, byte b) {
        this.a = b;
        this.b = pn8Var;
    }
}
