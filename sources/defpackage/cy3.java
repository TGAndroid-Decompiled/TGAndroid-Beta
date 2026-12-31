package defpackage;
public final class cy3 implements yjf {
    public final byte a;
    public final fz3 b;

    public cy3(fz3 fz3Var, byte b) {
        this.a = b;
        this.b = fz3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fz3 fz3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                jy0 jy0Var = fz3Var.c;
                boolean z = fz3Var.t1;
                boolean z2 = fz3Var.d;
                if (z != z2) {
                    fz3Var.t1 = z2;
                    jy0Var.clearAnimation();
                    float f = 0.0f;
                    if (fz3Var.d) {
                        int i = pm.q.y;
                        int i2 = fz3Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - fz3Var.w1, (-i2) / 3.0f));
                    }
                    jy0Var.animate().translationY(f).setDuration(250L).setInterpolator(kb.w).start();
                    return;
                }
                return;
            case 1:
                tr1 tr1Var = fz3Var.o1;
                if (!tr1Var.q() && tr1Var.getCurrentPosition() != num.intValue()) {
                    tr1Var.C(num.intValue());
                    ez3 ez3Var = fz3Var.p1;
                    ez3Var.J = num.intValue();
                    ez3Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = fz3.B1;
                fz3Var.C0(intValue);
                return;
        }
    }
}
