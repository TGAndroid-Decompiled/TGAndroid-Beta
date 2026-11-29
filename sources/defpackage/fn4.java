package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class fn4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final mn4 e;

    public fn4(mn4 mn4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = mn4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        mn4 mn4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = te4.A(f2, f3, f, f3);
                mn4Var.getClass();
                mn4Var.i.setX(A + (mn4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                mn4Var.l.setAlpha(f4);
                mn4Var.j.setAlpha(f4);
                return;
            default:
                float A2 = te4.A(f2, f3, f, f3);
                mn4Var.getClass();
                mn4Var.i.setX(A2 + (mn4Var.f.getWidth() - i));
                mn4Var.l.setAlpha(f);
                mn4Var.j.setAlpha(f);
                return;
        }
    }
}
