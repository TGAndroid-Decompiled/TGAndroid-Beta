package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class uq4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final br4 e;

    public uq4(br4 br4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = br4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        br4 br4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = rh4.z(f2, f3, f, f3);
                br4Var.getClass();
                br4Var.i.setX(z + (br4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                br4Var.l.setAlpha(f4);
                br4Var.j.setAlpha(f4);
                return;
            default:
                float z2 = rh4.z(f2, f3, f, f3);
                br4Var.getClass();
                br4Var.i.setX(z2 + (br4Var.f.getWidth() - i));
                br4Var.l.setAlpha(f);
                br4Var.j.setAlpha(f);
                return;
        }
    }
}
