package defpackage;
public final class gy3 implements xkc {
    public final byte a;
    public final kz3 b;

    public gy3(kz3 kz3Var, byte b) {
        this.a = b;
        this.b = kz3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kz3 kz3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                my0 my0Var = kz3Var.c;
                boolean z = kz3Var.q1;
                boolean z2 = kz3Var.d;
                if (z != z2) {
                    kz3Var.q1 = z2;
                    my0Var.clearAnimation();
                    float f = 0.0f;
                    if (kz3Var.d) {
                        int i = am.q.y;
                        int i2 = kz3Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - kz3Var.t1, (-i2) / 3.0f));
                    }
                    my0Var.animate().translationY(f).setDuration(250L).setInterpolator(jb.w).start();
                    return;
                }
                return;
            case 1:
                rs1 rs1Var = kz3Var.l1;
                if (!rs1Var.p() && rs1Var.getCurrentPosition() != num.intValue()) {
                    rs1Var.C(num.intValue());
                    jz3 jz3Var = kz3Var.m1;
                    jz3Var.G = num.intValue();
                    jz3Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = kz3.y1;
                kz3Var.C0(intValue);
                return;
        }
    }
}
