package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class aq4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final hq4 e;

    public aq4(hq4 hq4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = hq4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        hq4 hq4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = jo4.z(f2, f3, f, f3);
                hq4Var.getClass();
                hq4Var.i.setX(z + (hq4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                hq4Var.l.setAlpha(f4);
                hq4Var.j.setAlpha(f4);
                return;
            default:
                float z2 = jo4.z(f2, f3, f, f3);
                hq4Var.getClass();
                hq4Var.i.setX(z2 + (hq4Var.f.getWidth() - i));
                hq4Var.l.setAlpha(f);
                hq4Var.j.setAlpha(f);
                return;
        }
    }
}
