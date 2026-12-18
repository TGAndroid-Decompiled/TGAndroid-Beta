package defpackage;

import android.view.View;
public final class j32 extends to {
    public final byte b;
    public final d42 c;

    public j32(d42 d42Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = d42Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = d42Var;
                return;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        float f2;
        byte b = this.b;
        d42 d42Var = this.c;
        switch (b) {
            case 0:
                r32 r32Var = (r32) obj;
                d42Var.l1 = f;
                r32 r32Var2 = d42Var.L1;
                if (r32Var2 != null) {
                    if (!(r32Var2 instanceof y82) && !(d42Var.K1 instanceof y82)) {
                        r32Var2.setAlpha(f);
                        d42Var.K1.setAlpha(1.0f - f);
                        d42Var.L1.D(f);
                        d42Var.K1.D(1.0f - Math.min(1.0f, f / 0.7f));
                        nz nzVar = d42Var.i3;
                        if (nzVar.m) {
                            nzVar.n = f;
                            nzVar.o = f;
                        }
                    } else {
                        int max = Math.max(r32Var2.getWidth(), d42Var.K1.getWidth());
                        boolean z = d42Var.L1 instanceof y82;
                        r32 r32Var3 = d42Var.K1;
                        if (z) {
                            r32Var3.setTranslationX((-max) * f);
                            d42Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            r32Var3.setTranslationX(max * f);
                            d42Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    }
                    d42Var.d.invalidate();
                    return;
                }
                return;
            default:
                d42 d42Var2 = (d42) obj;
                y22 y22Var = d42Var.F2;
                int childCount = y22Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = y22Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = i83.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(i83.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            if (f6 <= 100.0f) {
                                f2 = 1.1f - (i83.i.getInterpolation(f6 / 100.0f) * 0.1f);
                            } else {
                                f2 = 1.0f;
                            }
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof u32) {
                        ((u32) childAt).a.setAttachScale(f2);
                    }
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                r32 r32Var = (r32) obj;
                return Float.valueOf(this.c.l1);
            default:
                d42 d42Var = (d42) obj;
                return Float.valueOf(0.0f);
        }
    }
}
