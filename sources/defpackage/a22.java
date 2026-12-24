package defpackage;

import android.view.View;
public final class a22 extends so {
    public final byte b;
    public final u22 c;

    public a22(u22 u22Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = u22Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = u22Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        u22 u22Var = this.c;
        switch (b) {
            case 0:
                i22 i22Var = (i22) obj;
                u22Var.i1 = f;
                i22 i22Var2 = u22Var.I1;
                if (i22Var2 != null) {
                    if (!(i22Var2 instanceof q72) && !(u22Var.H1 instanceof q72)) {
                        i22Var2.setAlpha(f);
                        u22Var.H1.setAlpha(1.0f - f);
                        u22Var.I1.E(f);
                        u22Var.H1.E(1.0f - Math.min(1.0f, f / 0.7f));
                        iz izVar = u22Var.f3;
                        if (izVar.m) {
                            izVar.n = f;
                            izVar.o = f;
                        }
                    } else {
                        int max = Math.max(i22Var2.getWidth(), u22Var.H1.getWidth());
                        boolean z = u22Var.I1 instanceof q72;
                        i22 i22Var3 = u22Var.H1;
                        if (z) {
                            i22Var3.setTranslationX((-max) * f);
                            u22Var.I1.setTranslationX((1.0f - f) * max);
                        } else {
                            i22Var3.setTranslationX(max * f);
                            u22Var.I1.setTranslationX((1.0f - f) * (-max));
                        }
                    }
                    u22Var.d.invalidate();
                    return;
                }
                return;
            default:
                u22 u22Var2 = (u22) obj;
                p12 p12Var = u22Var.C2;
                int childCount = p12Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = p12Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = a73.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(a73.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            if (f6 <= 100.0f) {
                                f2 = 1.1f - (a73.i.getInterpolation(f6 / 100.0f) * 0.1f);
                            } else {
                                f2 = 1.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof l22) {
                        ((l22) childAt).a.setAttachScale(f2);
                    }
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                i22 i22Var = (i22) obj;
                return Float.valueOf(this.c.i1);
            default:
                u22 u22Var = (u22) obj;
                return Float.valueOf(0.0f);
        }
    }
}
