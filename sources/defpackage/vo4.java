package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class vo4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final cp4 e;

    public vo4(cp4 cp4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = cp4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        cp4 cp4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = jg4.A(f2, f3, f, f3);
                cp4Var.getClass();
                cp4Var.i.setX(A + (cp4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                cp4Var.l.setAlpha(f4);
                cp4Var.j.setAlpha(f4);
                return;
            default:
                float A2 = jg4.A(f2, f3, f, f3);
                cp4Var.getClass();
                cp4Var.i.setX(A2 + (cp4Var.f.getWidth() - i));
                cp4Var.l.setAlpha(f);
                cp4Var.j.setAlpha(f);
                return;
        }
    }
}
