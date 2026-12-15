package defpackage;

import android.view.View;
public final class h22 extends so {
    public final byte b;
    public final b32 c;

    public h22(b32 b32Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = b32Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = b32Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        b32 b32Var = this.c;
        switch (b) {
            case 0:
                p22 p22Var = (p22) obj;
                b32Var.i1 = f;
                p22 p22Var2 = b32Var.I1;
                if (p22Var2 != null) {
                    if (!(p22Var2 instanceof v72) && !(b32Var.H1 instanceof v72)) {
                        p22Var2.setAlpha(f);
                        b32Var.H1.setAlpha(1.0f - f);
                        b32Var.I1.E(f);
                        b32Var.H1.E(1.0f - Math.min(1.0f, f / 0.7f));
                        iz izVar = b32Var.f3;
                        if (izVar.m) {
                            izVar.n = f;
                            izVar.o = f;
                        }
                    } else {
                        int max = Math.max(p22Var2.getWidth(), b32Var.H1.getWidth());
                        boolean z = b32Var.I1 instanceof v72;
                        p22 p22Var3 = b32Var.H1;
                        if (z) {
                            p22Var3.setTranslationX((-max) * f);
                            b32Var.I1.setTranslationX((1.0f - f) * max);
                        } else {
                            p22Var3.setTranslationX(max * f);
                            b32Var.I1.setTranslationX((1.0f - f) * (-max));
                        }
                    }
                    b32Var.d.invalidate();
                    return;
                }
                return;
            default:
                b32 b32Var2 = (b32) obj;
                w12 w12Var = b32Var.C2;
                int childCount = w12Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = w12Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = f73.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(f73.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            if (f6 <= 100.0f) {
                                f2 = 1.1f - (f73.i.getInterpolation(f6 / 100.0f) * 0.1f);
                            } else {
                                f2 = 1.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof s22) {
                        ((s22) childAt).a.setAttachScale(f2);
                    }
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                p22 p22Var = (p22) obj;
                return Float.valueOf(this.c.i1);
            default:
                b32 b32Var = (b32) obj;
                return Float.valueOf(0.0f);
        }
    }
}
