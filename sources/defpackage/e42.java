package defpackage;

import android.view.View;
public final class e42 extends tp {
    public final byte b;
    public final y42 c;

    public e42(y42 y42Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = y42Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = y42Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        y42 y42Var = this.c;
        switch (b) {
            case 0:
                m42 m42Var = (m42) obj;
                y42Var.l1 = f;
                m42 m42Var2 = y42Var.L1;
                if (m42Var2 != null) {
                    if (!(m42Var2 instanceof t92) && !(y42Var.K1 instanceof t92)) {
                        m42Var2.setAlpha(f);
                        y42Var.K1.setAlpha(1.0f - f);
                        y42Var.L1.E(f);
                        y42Var.K1.E(1.0f - Math.min(1.0f, f / 0.7f));
                        p00 p00Var = y42Var.i3;
                        if (p00Var.m) {
                            p00Var.n = f;
                            p00Var.o = f;
                        }
                    } else {
                        int max = Math.max(m42Var2.getWidth(), y42Var.K1.getWidth());
                        boolean z = y42Var.L1 instanceof t92;
                        m42 m42Var3 = y42Var.K1;
                        if (z) {
                            m42Var3.setTranslationX((-max) * f);
                            y42Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            m42Var3.setTranslationX(max * f);
                            y42Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    }
                    y42Var.d.invalidate();
                    return;
                }
                return;
            default:
                y42 y42Var2 = (y42) obj;
                t32 t32Var = y42Var.F2;
                int childCount = t32Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = t32Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = k93.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(k93.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            if (f6 <= 100.0f) {
                                f2 = 1.1f - (k93.i.getInterpolation(f6 / 100.0f) * 0.1f);
                            } else {
                                f2 = 1.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof p42) {
                        ((p42) childAt).a.setAttachScale(f2);
                    }
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                m42 m42Var = (m42) obj;
                return Float.valueOf(this.c.l1);
            default:
                y42 y42Var = (y42) obj;
                return Float.valueOf(0.0f);
        }
    }
}
