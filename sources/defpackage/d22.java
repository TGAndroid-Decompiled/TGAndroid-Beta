package defpackage;

import android.view.View;
public final class d22 extends fo {
    public final byte b;
    public final x22 c;

    public d22(x22 x22Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = x22Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = x22Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        x22 x22Var = this.c;
        switch (b) {
            case 0:
                l22 l22Var = (l22) obj;
                x22Var.i1 = f;
                l22 l22Var2 = x22Var.I1;
                if (l22Var2 != null) {
                    if (!(l22Var2 instanceof q72) && !(x22Var.H1 instanceof q72)) {
                        l22Var2.setAlpha(f);
                        x22Var.H1.setAlpha(1.0f - f);
                        x22Var.I1.C(f);
                        x22Var.H1.C(1.0f - Math.min(1.0f, f / 0.7f));
                        yy yyVar = x22Var.f3;
                        if (yyVar.m) {
                            yyVar.n = f;
                            yyVar.o = f;
                        }
                    } else {
                        int max = Math.max(l22Var2.getWidth(), x22Var.H1.getWidth());
                        boolean z = x22Var.I1 instanceof q72;
                        l22 l22Var3 = x22Var.H1;
                        if (z) {
                            l22Var3.setTranslationX((-max) * f);
                            x22Var.I1.setTranslationX((1.0f - f) * max);
                        } else {
                            l22Var3.setTranslationX(max * f);
                            x22Var.I1.setTranslationX((1.0f - f) * (-max));
                        }
                    }
                    x22Var.d.invalidate();
                    return;
                }
                return;
            default:
                x22 x22Var2 = (x22) obj;
                s12 s12Var = x22Var.C2;
                int childCount = s12Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = s12Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = k63.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(k63.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            if (f6 <= 100.0f) {
                                f2 = 1.1f - (k63.i.getInterpolation(f6 / 100.0f) * 0.1f);
                            } else {
                                f2 = 1.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof o22) {
                        ((o22) childAt).a.setAttachScale(f2);
                    }
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                l22 l22Var = (l22) obj;
                return Float.valueOf(this.c.i1);
            default:
                x22 x22Var = (x22) obj;
                return Float.valueOf(0.0f);
        }
    }
}
