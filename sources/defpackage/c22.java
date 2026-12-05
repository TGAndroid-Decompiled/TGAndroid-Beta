package defpackage;

import android.view.View;
public final class c22 extends fo {
    public final byte b;
    public final w22 c;

    public c22(w22 w22Var, byte b) {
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
                w22Var.i1 = f;
                k22 k22Var2 = w22Var.I1;
                if (k22Var2 != null) {
                    if (!(k22Var2 instanceof p72) && !(w22Var.H1 instanceof p72)) {
                        k22Var2.setAlpha(f);
                        w22Var.H1.setAlpha(1.0f - f);
                        w22Var.I1.D(f);
                        w22Var.H1.D(1.0f - Math.min(1.0f, f / 0.7f));
                        yy yyVar = w22Var.f3;
                        if (yyVar.m) {
                            yyVar.n = f;
                            yyVar.o = f;
                        }
                    } else {
                        int max = Math.max(k22Var2.getWidth(), w22Var.H1.getWidth());
                        boolean z = w22Var.I1 instanceof p72;
                        k22 k22Var3 = w22Var.H1;
                        if (z) {
                            k22Var3.setTranslationX((-max) * f);
                            w22Var.I1.setTranslationX((1.0f - f) * max);
                        } else {
                            k22Var3.setTranslationX(max * f);
                            w22Var.I1.setTranslationX((1.0f - f) * (-max));
                        }
                    }
                    w22Var.d.invalidate();
                    return;
                }
                return;
            default:
                w22 w22Var2 = (w22) obj;
                r12 r12Var = w22Var.C2;
                int childCount = r12Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = r12Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = j63.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(j63.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            if (f6 <= 100.0f) {
                                f2 = 1.1f - (j63.i.getInterpolation(f6 / 100.0f) * 0.1f);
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
                return Float.valueOf(this.c.i1);
            default:
                w22 w22Var = (w22) obj;
                return Float.valueOf(0.0f);
        }
    }
}
