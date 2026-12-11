package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class kp4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final rp4 e;

    public kp4(rp4 rp4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = rp4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        rp4 rp4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = ah4.A(f2, f3, f, f3);
                rp4Var.getClass();
                rp4Var.i.setX(A + (rp4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                rp4Var.l.setAlpha(f4);
                rp4Var.j.setAlpha(f4);
                return;
            default:
                float A2 = ah4.A(f2, f3, f, f3);
                rp4Var.getClass();
                rp4Var.i.setX(A2 + (rp4Var.f.getWidth() - i));
                rp4Var.l.setAlpha(f);
                rp4Var.j.setAlpha(f);
                return;
        }
    }
}
