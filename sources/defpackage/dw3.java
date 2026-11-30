package defpackage;
public final class dw3 implements gfc {
    public final byte a;
    public final ix3 b;

    public dw3(ix3 ix3Var, byte b) {
        this.a = b;
        this.b = ix3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ix3 ix3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ex0 ex0Var = ix3Var.c;
                boolean z = ix3Var.u1;
                boolean z2 = ix3Var.d;
                if (z != z2) {
                    ix3Var.u1 = z2;
                    ex0Var.clearAnimation();
                    float f = 0.0f;
                    if (ix3Var.d) {
                        int i = gl.q.y;
                        int i2 = ix3Var.f;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - ix3Var.x1, (-i2) / 3.0f));
                    }
                    ex0Var.animate().translationY(f).setDuration(250L).setInterpolator(gb.w).start();
                    return;
                }
                return;
            case 1:
                kr1 kr1Var = ix3Var.p1;
                if (!kr1Var.s() && kr1Var.getCurrentPosition() != num.intValue()) {
                    kr1Var.F(num.intValue());
                    hx3 hx3Var = ix3Var.q1;
                    hx3Var.G = num.intValue();
                    hx3Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = ix3.C1;
                ix3Var.I0(intValue);
                return;
        }
    }
}
