package defpackage;
public final class ay3 implements fkc {
    public final byte a;
    public final ez3 b;

    public ay3(ez3 ez3Var, byte b) {
        this.a = b;
        this.b = ez3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ez3 ez3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                cy0 cy0Var = ez3Var.c;
                boolean z = ez3Var.q1;
                boolean z2 = ez3Var.d;
                if (z != z2) {
                    ez3Var.q1 = z2;
                    cy0Var.clearAnimation();
                    float f = 0.0f;
                    if (ez3Var.d) {
                        int i = pl.q.y;
                        int i2 = ez3Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - ez3Var.t1, (-i2) / 3.0f));
                    }
                    cy0Var.animate().translationY(f).setDuration(250L).setInterpolator(hb.w).start();
                    return;
                }
                return;
            case 1:
                is1 is1Var = ez3Var.l1;
                if (!is1Var.r() && is1Var.getCurrentPosition() != num.intValue()) {
                    is1Var.D(num.intValue());
                    dz3 dz3Var = ez3Var.m1;
                    dz3Var.G = num.intValue();
                    dz3Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = ez3.y1;
                ez3Var.C0(intValue);
                return;
        }
    }
}
