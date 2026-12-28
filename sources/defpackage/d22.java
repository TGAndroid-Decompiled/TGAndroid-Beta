package defpackage;

import android.view.View;
public final class d22 extends ep {
    public final byte b;
    public final v22 c;

    public d22(v22 v22Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = v22Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = v22Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        v22 v22Var = this.c;
        switch (b) {
            case 0:
                j22 j22Var = (j22) obj;
                v22Var.l1 = f;
                j22 j22Var2 = v22Var.L1;
                if (j22Var2 != null) {
                    if (!(j22Var2 instanceof o72) && !(v22Var.K1 instanceof o72)) {
                        j22Var2.setAlpha(f);
                        v22Var.K1.setAlpha(1.0f - f);
                        v22Var.L1.D(f);
                        v22Var.K1.D(1.0f - Math.min(1.0f, f / 0.7f));
                        yz yzVar = v22Var.i3;
                        if (yzVar.m) {
                            yzVar.n = f;
                            yzVar.o = f;
                        }
                    } else {
                        int max = Math.max(j22Var2.getWidth(), v22Var.K1.getWidth());
                        boolean z = v22Var.L1 instanceof o72;
                        j22 j22Var3 = v22Var.K1;
                        if (z) {
                            j22Var3.setTranslationX((-max) * f);
                            v22Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            j22Var3.setTranslationX(max * f);
                            v22Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    }
                    v22Var.d.invalidate();
                    return;
                }
                return;
            default:
                v22 v22Var2 = (v22) obj;
                t12 t12Var = v22Var.F2;
                int childCount = t12Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = t12Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = h63.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(h63.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            if (f6 <= 100.0f) {
                                f2 = 1.1f - (h63.i.getInterpolation(f6 / 100.0f) * 0.1f);
                            } else {
                                f2 = 1.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof m22) {
                        ((m22) childAt).a.setAttachScale(f2);
                    }
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                j22 j22Var = (j22) obj;
                return Float.valueOf(this.c.l1);
            default:
                v22 v22Var = (v22) obj;
                return Float.valueOf(0.0f);
        }
    }
}
