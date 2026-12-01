package defpackage;

import android.view.View;
public final class p12 extends qn {
    public final byte b;
    public final j22 c;

    public p12(j22 j22Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = j22Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = j22Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        j22 j22Var = this.c;
        switch (b) {
            case 0:
                x12 x12Var = (x12) obj;
                j22Var.i1 = f;
                x12 x12Var2 = j22Var.I1;
                if (x12Var2 != null) {
                    if (!(x12Var2 instanceof c72) && !(j22Var.H1 instanceof c72)) {
                        x12Var2.setAlpha(f);
                        j22Var.H1.setAlpha(1.0f - f);
                        j22Var.I1.E(f);
                        j22Var.H1.E(1.0f - Math.min(1.0f, f / 0.7f));
                        ky kyVar = j22Var.f3;
                        if (kyVar.m) {
                            kyVar.n = f;
                            kyVar.o = f;
                        }
                    } else {
                        int max = Math.max(x12Var2.getWidth(), j22Var.H1.getWidth());
                        boolean z = j22Var.I1 instanceof c72;
                        x12 x12Var3 = j22Var.H1;
                        if (z) {
                            x12Var3.setTranslationX((-max) * f);
                            j22Var.I1.setTranslationX((1.0f - f) * max);
                        } else {
                            x12Var3.setTranslationX(max * f);
                            j22Var.I1.setTranslationX((1.0f - f) * (-max));
                        }
                    }
                    j22Var.d.invalidate();
                    return;
                }
                return;
            default:
                j22 j22Var2 = (j22) obj;
                e12 e12Var = j22Var.C2;
                int childCount = e12Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = e12Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = q53.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(q53.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            if (f6 <= 100.0f) {
                                f2 = 1.1f - (q53.i.getInterpolation(f6 / 100.0f) * 0.1f);
                            } else {
                                f2 = 1.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof a22) {
                        ((a22) childAt).a.setAttachScale(f2);
                    }
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                x12 x12Var = (x12) obj;
                return Float.valueOf(this.c.i1);
            default:
                j22 j22Var = (j22) obj;
                return Float.valueOf(0.0f);
        }
    }
}
