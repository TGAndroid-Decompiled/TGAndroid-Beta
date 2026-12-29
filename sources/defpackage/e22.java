package defpackage;

import android.view.View;
public final class e22 extends ep {
    public final byte b;
    public final w22 c;

    public e22(w22 w22Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = w22Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = w22Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        w22 w22Var = this.c;
        switch (b) {
            case 0:
                k22 k22Var = (k22) obj;
                w22Var.l1 = f;
                k22 k22Var2 = w22Var.L1;
                if (k22Var2 != null) {
                    if (!(k22Var2 instanceof p72) && !(w22Var.K1 instanceof p72)) {
                        k22Var2.setAlpha(f);
                        w22Var.K1.setAlpha(1.0f - f);
                        w22Var.L1.D(f);
                        w22Var.K1.D(1.0f - Math.min(1.0f, f / 0.7f));
                        yz yzVar = w22Var.i3;
                        if (yzVar.m) {
                            yzVar.n = f;
                            yzVar.o = f;
                        }
                    } else {
                        int max = Math.max(k22Var2.getWidth(), w22Var.K1.getWidth());
                        boolean z = w22Var.L1 instanceof p72;
                        k22 k22Var3 = w22Var.K1;
                        if (z) {
                            k22Var3.setTranslationX((-max) * f);
                            w22Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            k22Var3.setTranslationX(max * f);
                            w22Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    }
                    w22Var.d.invalidate();
                    return;
                }
                return;
            default:
                w22 w22Var2 = (w22) obj;
                u12 u12Var = w22Var.F2;
                int childCount = u12Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = u12Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = i63.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(i63.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            if (f6 <= 100.0f) {
                                f2 = 1.1f - (i63.i.getInterpolation(f6 / 100.0f) * 0.1f);
                            } else {
                                f2 = 1.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof n22) {
                        ((n22) childAt).a.setAttachScale(f2);
                    }
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                k22 k22Var = (k22) obj;
                return Float.valueOf(this.c.l1);
            default:
                w22 w22Var = (w22) obj;
                return Float.valueOf(0.0f);
        }
    }
}
