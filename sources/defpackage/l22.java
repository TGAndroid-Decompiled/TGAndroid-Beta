package defpackage;

import android.view.View;
public final class l22 extends ro {
    public final byte b;
    public final f32 c;

    public l22(f32 f32Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = f32Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = f32Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        f32 f32Var = this.c;
        switch (b) {
            case 0:
                t22 t22Var = (t22) obj;
                f32Var.i1 = f;
                t22 t22Var2 = f32Var.I1;
                if (t22Var2 != null) {
                    if (!(t22Var2 instanceof y72) && !(f32Var.H1 instanceof y72)) {
                        t22Var2.setAlpha(f);
                        f32Var.H1.setAlpha(1.0f - f);
                        f32Var.I1.E(f);
                        f32Var.H1.E(1.0f - Math.min(1.0f, f / 0.7f));
                        jz jzVar = f32Var.f3;
                        if (jzVar.m) {
                            jzVar.n = f;
                            jzVar.o = f;
                        }
                    } else {
                        int max = Math.max(t22Var2.getWidth(), f32Var.H1.getWidth());
                        boolean z = f32Var.I1 instanceof y72;
                        t22 t22Var3 = f32Var.H1;
                        if (z) {
                            t22Var3.setTranslationX((-max) * f);
                            f32Var.I1.setTranslationX((1.0f - f) * max);
                        } else {
                            t22Var3.setTranslationX(max * f);
                            f32Var.I1.setTranslationX((1.0f - f) * (-max));
                        }
                    }
                    f32Var.d.invalidate();
                    return;
                }
                return;
            default:
                f32 f32Var2 = (f32) obj;
                a22 a22Var = f32Var.C2;
                int childCount = a22Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = a22Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = t63.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(t63.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            if (f6 <= 100.0f) {
                                f2 = 1.1f - (t63.i.getInterpolation(f6 / 100.0f) * 0.1f);
                            } else {
                                f2 = 1.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof w22) {
                        ((w22) childAt).a.setAttachScale(f2);
                    }
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                t22 t22Var = (t22) obj;
                return Float.valueOf(this.c.i1);
            default:
                f32 f32Var = (f32) obj;
                return Float.valueOf(0.0f);
        }
    }
}
