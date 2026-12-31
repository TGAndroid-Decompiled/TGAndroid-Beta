package defpackage;

import android.view.View;
public final class a12 extends gp {
    public final byte b;
    public final s12 c;

    public a12(s12 s12Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = s12Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = s12Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        s12 s12Var = this.c;
        switch (b) {
            case 0:
                g12 g12Var = (g12) obj;
                s12Var.l1 = f;
                g12 g12Var2 = s12Var.L1;
                if (g12Var2 != null) {
                    if (!(g12Var2 instanceof k62) && !(s12Var.K1 instanceof k62)) {
                        g12Var2.setAlpha(f);
                        s12Var.K1.setAlpha(1.0f - f);
                        s12Var.L1.D(f);
                        s12Var.K1.D(1.0f - Math.min(1.0f, f / 0.7f));
                        uz uzVar = s12Var.i3;
                        if (uzVar.m) {
                            uzVar.n = f;
                            uzVar.o = f;
                        }
                    } else {
                        int max = Math.max(g12Var2.getWidth(), s12Var.K1.getWidth());
                        boolean z = s12Var.L1 instanceof k62;
                        g12 g12Var3 = s12Var.K1;
                        if (z) {
                            g12Var3.setTranslationX((-max) * f);
                            s12Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            g12Var3.setTranslationX(max * f);
                            s12Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    }
                    s12Var.d.invalidate();
                    return;
                }
                return;
            default:
                s12 s12Var2 = (s12) obj;
                q02 q02Var = s12Var.F2;
                int childCount = q02Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = q02Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = t43.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(t43.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            if (f6 <= 100.0f) {
                                f2 = 1.1f - (t43.i.getInterpolation(f6 / 100.0f) * 0.1f);
                            } else {
                                f2 = 1.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof j12) {
                        ((j12) childAt).a.setAttachScale(f2);
                    }
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                g12 g12Var = (g12) obj;
                return Float.valueOf(this.c.l1);
            default:
                s12 s12Var = (s12) obj;
                return Float.valueOf(0.0f);
        }
    }
}
