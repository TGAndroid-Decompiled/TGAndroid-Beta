package defpackage;
public final class r14 implements yvc {
    public final byte a;
    public final v24 b;

    public r14(v24 v24Var, byte b) {
        this.a = b;
        this.b = v24Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        v24 v24Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                az0 az0Var = v24Var.c;
                boolean z = v24Var.t1;
                boolean z2 = v24Var.d;
                if (z != z2) {
                    v24Var.t1 = z2;
                    az0Var.clearAnimation();
                    float f = 0.0f;
                    if (v24Var.d) {
                        int i = cm.q.y;
                        int i2 = v24Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - v24Var.w1, (-i2) / 3.0f));
                    }
                    az0Var.animate().translationY(f).setDuration(250L).setInterpolator(kb.w).start();
                    return;
                }
                return;
            case 1:
                jt1 jt1Var = v24Var.o1;
                if (!jt1Var.s() && jt1Var.getCurrentPosition() != num.intValue()) {
                    jt1Var.E(num.intValue());
                    u24 u24Var = v24Var.p1;
                    u24Var.J = num.intValue();
                    u24Var.invalidate();
                    return;
                }
                return;
            default:
                int intValue = num.intValue();
                int i3 = v24.B1;
                v24Var.C0(intValue);
                return;
        }
    }
}
