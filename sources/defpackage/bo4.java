package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class bo4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final io4 e;

    public bo4(io4 io4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = io4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        io4 io4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = nf4.A(f2, f3, f, f3);
                io4Var.getClass();
                io4Var.i.setX(A + (io4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                io4Var.l.setAlpha(f4);
                io4Var.j.setAlpha(f4);
                return;
            default:
                float A2 = nf4.A(f2, f3, f, f3);
                io4Var.getClass();
                io4Var.i.setX(A2 + (io4Var.f.getWidth() - i));
                io4Var.l.setAlpha(f);
                io4Var.j.setAlpha(f);
                return;
        }
    }
}
