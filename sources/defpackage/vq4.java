package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class vq4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final cr4 e;

    public vq4(cr4 cr4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = cr4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        cr4 cr4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = sh4.z(f2, f3, f, f3);
                cr4Var.getClass();
                cr4Var.i.setX(z + (cr4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                cr4Var.l.setAlpha(f4);
                cr4Var.j.setAlpha(f4);
                return;
            default:
                float z2 = sh4.z(f2, f3, f, f3);
                cr4Var.getClass();
                cr4Var.i.setX(z2 + (cr4Var.f.getWidth() - i));
                cr4Var.l.setAlpha(f);
                cr4Var.j.setAlpha(f);
                return;
        }
    }
}
