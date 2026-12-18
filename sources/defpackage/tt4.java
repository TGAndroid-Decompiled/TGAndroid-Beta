package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class tt4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final au4 e;

    public tt4(au4 au4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = au4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        au4 au4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = nk4.z(f2, f3, f, f3);
                au4Var.getClass();
                au4Var.i.setX(z + (au4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                au4Var.l.setAlpha(f4);
                au4Var.j.setAlpha(f4);
                return;
            default:
                float z2 = nk4.z(f2, f3, f, f3);
                au4Var.getClass();
                au4Var.i.setX(z2 + (au4Var.f.getWidth() - i));
                au4Var.l.setAlpha(f);
                au4Var.j.setAlpha(f);
                return;
        }
    }
}
