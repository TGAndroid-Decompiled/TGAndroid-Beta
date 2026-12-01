package defpackage;
public final class ex3 implements vhc {
    public final byte a;
    public final iy3 b;

    public ex3(iy3 iy3Var, byte b) {
        this.a = b;
        this.b = iy3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        iy3 iy3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                px0 px0Var = iy3Var.c;
                boolean z = iy3Var.q1;
                boolean z2 = iy3Var.d;
                if (z != z2) {
                    iy3Var.q1 = z2;
                    px0Var.clearAnimation();
                    float f = 0.0f;
                    if (iy3Var.d) {
                        int i = gl.q.y;
                        int i2 = iy3Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - iy3Var.t1, (-i2) / 3.0f));
                    }
                    px0Var.animate().translationY(f).setDuration(250L).setInterpolator(gb.w).start();
                    return;
                }
                return;
            case 1:
                vr1 vr1Var = iy3Var.l1;
                if (!vr1Var.q() && vr1Var.getCurrentPosition() != num.intValue()) {
                    vr1Var.E(num.intValue());
                    hy3 hy3Var = iy3Var.m1;
                    hy3Var.G = num.intValue();
                    hy3Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = iy3.y1;
                iy3Var.C0(intValue);
                return;
        }
    }
}
