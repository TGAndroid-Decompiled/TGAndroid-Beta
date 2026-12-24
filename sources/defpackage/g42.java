package defpackage;

import android.view.View;
public final class g42 extends tp {
    public final byte b;
    public final a52 c;

    public g42(a52 a52Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = a52Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = a52Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        a52 a52Var = this.c;
        switch (b) {
            case 0:
                o42 o42Var = (o42) obj;
                a52Var.l1 = f;
                o42 o42Var2 = a52Var.L1;
                if (o42Var2 != null) {
                    if (!(o42Var2 instanceof v92) && !(a52Var.K1 instanceof v92)) {
                        o42Var2.setAlpha(f);
                        a52Var.K1.setAlpha(1.0f - f);
                        a52Var.L1.E(f);
                        a52Var.K1.E(1.0f - Math.min(1.0f, f / 0.7f));
                        p00 p00Var = a52Var.i3;
                        if (p00Var.m) {
                            p00Var.n = f;
                            p00Var.o = f;
                        }
                    } else {
                        int max = Math.max(o42Var2.getWidth(), a52Var.K1.getWidth());
                        boolean z = a52Var.L1 instanceof v92;
                        o42 o42Var3 = a52Var.K1;
                        if (z) {
                            o42Var3.setTranslationX((-max) * f);
                            a52Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            o42Var3.setTranslationX(max * f);
                            a52Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    }
                    a52Var.d.invalidate();
                    return;
                }
                return;
            default:
                a52 a52Var2 = (a52) obj;
                v32 v32Var = a52Var.F2;
                int childCount = v32Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = v32Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = m93.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(m93.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            if (f6 <= 100.0f) {
                                f2 = 1.1f - (m93.i.getInterpolation(f6 / 100.0f) * 0.1f);
                            } else {
                                f2 = 1.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof r42) {
                        ((r42) childAt).a.setAttachScale(f2);
                    }
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                o42 o42Var = (o42) obj;
                return Float.valueOf(this.c.l1);
            default:
                a52 a52Var = (a52) obj;
                return Float.valueOf(0.0f);
        }
    }
}
