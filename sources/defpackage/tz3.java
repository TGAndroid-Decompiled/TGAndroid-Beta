package defpackage;
public final class tz3 implements ubf {
    public final byte a;
    public final w04 b;

    public tz3(w04 w04Var, byte b) {
        this.a = b;
        this.b = w04Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        w04 w04Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                uy0 uy0Var = w04Var.c;
                boolean z = w04Var.t1;
                boolean z2 = w04Var.d;
                if (z != z2) {
                    w04Var.t1 = z2;
                    uy0Var.clearAnimation();
                    float f = 0.0f;
                    if (w04Var.d) {
                        int i = nm.q.y;
                        int i2 = w04Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - w04Var.w1, (-i2) / 3.0f));
                    }
                    uy0Var.animate().translationY(f).setDuration(250L).setInterpolator(ib.w).start();
                    return;
                }
                return;
            case 1:
                os1 os1Var = w04Var.o1;
                if (!os1Var.s() && os1Var.getCurrentPosition() != num.intValue()) {
                    os1Var.E(num.intValue());
                    v04 v04Var = w04Var.p1;
                    v04Var.J = num.intValue();
                    v04Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = w04.B1;
                w04Var.D0(intValue);
                return;
        }
    }
}
