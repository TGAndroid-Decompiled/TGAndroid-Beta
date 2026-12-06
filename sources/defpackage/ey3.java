package defpackage;
public final class ey3 implements mkc {
    public final byte a;
    public final iz3 b;

    public ey3(iz3 iz3Var, byte b) {
        this.a = b;
        this.b = iz3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        iz3 iz3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                hy0 hy0Var = iz3Var.c;
                boolean z = iz3Var.q1;
                boolean z2 = iz3Var.d;
                if (z != z2) {
                    iz3Var.q1 = z2;
                    hy0Var.clearAnimation();
                    float f = 0.0f;
                    if (iz3Var.d) {
                        int i = ul.q.y;
                        int i2 = iz3Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - iz3Var.t1, (-i2) / 3.0f));
                    }
                    hy0Var.animate().translationY(f).setDuration(250L).setInterpolator(jb.w).start();
                    return;
                }
                return;
            case 1:
                os1 os1Var = iz3Var.l1;
                if (!os1Var.r() && os1Var.getCurrentPosition() != num.intValue()) {
                    os1Var.E(num.intValue());
                    hz3 hz3Var = iz3Var.m1;
                    hz3Var.G = num.intValue();
                    hz3Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = iz3.y1;
                iz3Var.C0(intValue);
                return;
        }
    }
}
