package defpackage;
public final class u24 implements qhe {
    public final byte a;
    public final y34 b;

    public u24(y34 y34Var, byte b) {
        this.a = b;
        this.b = y34Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        y34 y34Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                uz0 uz0Var = y34Var.c;
                boolean z = y34Var.t1;
                boolean z2 = y34Var.d;
                if (z != z2) {
                    y34Var.t1 = z2;
                    uz0Var.clearAnimation();
                    float f = 0.0f;
                    if (y34Var.d) {
                        int i = an.q.y;
                        int i2 = y34Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - y34Var.w1, (-i2) / 3.0f));
                    }
                    uz0Var.animate().translationY(f).setDuration(250L).setInterpolator(kb.w).start();
                    return;
                }
                return;
            case 1:
                zt1 zt1Var = y34Var.o1;
                if (!zt1Var.r() && zt1Var.getCurrentPosition() != num.intValue()) {
                    zt1Var.E(num.intValue());
                    x34 x34Var = y34Var.p1;
                    x34Var.J = num.intValue();
                    x34Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = y34.B1;
                y34Var.D0(intValue);
                return;
        }
    }
}
