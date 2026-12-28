package defpackage;
public final class sz3 implements d8f {
    public final byte a;
    public final v04 b;

    public sz3(v04 v04Var, byte b) {
        this.a = b;
        this.b = v04Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        v04 v04Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                uy0 uy0Var = v04Var.c;
                boolean z = v04Var.t1;
                boolean z2 = v04Var.d;
                if (z != z2) {
                    v04Var.t1 = z2;
                    uy0Var.clearAnimation();
                    float f = 0.0f;
                    if (v04Var.d) {
                        int i = nm.q.y;
                        int i2 = v04Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - v04Var.w1, (-i2) / 3.0f));
                    }
                    uy0Var.animate().translationY(f).setDuration(250L).setInterpolator(ib.w).start();
                    return;
                }
                return;
            case 1:
                ms1 ms1Var = v04Var.o1;
                if (!ms1Var.s() && ms1Var.getCurrentPosition() != num.intValue()) {
                    ms1Var.E(num.intValue());
                    u04 u04Var = v04Var.p1;
                    u04Var.J = num.intValue();
                    u04Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = v04.B1;
                v04Var.D0(intValue);
                return;
        }
    }
}
