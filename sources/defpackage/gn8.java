package defpackage;
public final class gn8 implements Runnable {
    public final byte a;
    public final on8 b;

    public gn8(on8 on8Var, boolean z) {
        this.a = (byte) 0;
        this.b = on8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        on8 on8Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new gn8(on8Var, (byte) 3));
                ld2 ld2Var = on8Var.M;
                if (ld2Var != null) {
                    ld2Var.setVisibility(0);
                    ld2 ld2Var2 = on8Var.M;
                    ld2Var2.g6 = null;
                    ld2Var2.invalidate();
                }
                uu1 uu1Var = on8Var.f0;
                if (uu1Var != null) {
                    ol.d3(uu1Var);
                    on8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                on8Var.b(false);
                return;
            case 2:
                on8Var.b(false);
                return;
            default:
                on8Var.c();
                return;
        }
    }

    public gn8(on8 on8Var, byte b) {
        this.a = b;
        this.b = on8Var;
    }
}
