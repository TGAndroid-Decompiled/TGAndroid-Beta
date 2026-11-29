package defpackage;
public final class ax3 implements rfc {
    public final byte a;
    public final fy3 b;

    public ax3(fy3 fy3Var, byte b) {
        this.a = b;
        this.b = fy3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fy3 fy3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                dy0 dy0Var = fy3Var.c;
                boolean z = fy3Var.u1;
                boolean z2 = fy3Var.d;
                if (z != z2) {
                    fy3Var.u1 = z2;
                    dy0Var.clearAnimation();
                    float f = 0.0f;
                    if (fy3Var.d) {
                        int i = hm.q.y;
                        int i2 = fy3Var.f;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - fy3Var.x1, (-i2) / 3.0f));
                    }
                    dy0Var.animate().translationY(f).setDuration(250L).setInterpolator(hb.w).start();
                    return;
                }
                return;
            case 1:
                is1 is1Var = fy3Var.p1;
                if (!is1Var.s() && is1Var.getCurrentPosition() != num.intValue()) {
                    is1Var.F(num.intValue());
                    ey3 ey3Var = fy3Var.q1;
                    ey3Var.G = num.intValue();
                    ey3Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = fy3.C1;
                fy3Var.I0(intValue);
                return;
        }
    }
}
