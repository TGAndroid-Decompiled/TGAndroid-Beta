package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class en4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final ln4 e;

    public en4(ln4 ln4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = ln4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        ln4 ln4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = se4.A(f2, f3, f, f3);
                ln4Var.getClass();
                ln4Var.i.setX(A + (ln4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                ln4Var.l.setAlpha(f4);
                ln4Var.j.setAlpha(f4);
                return;
            default:
                float A2 = se4.A(f2, f3, f, f3);
                ln4Var.getClass();
                ln4Var.i.setX(A2 + (ln4Var.f.getWidth() - i));
                ln4Var.l.setAlpha(f);
                ln4Var.j.setAlpha(f);
                return;
        }
    }
}
