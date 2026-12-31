package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class jo4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final qo4 e;

    public jo4(qo4 qo4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = qo4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        qo4 qo4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = of4.A(f2, f3, f, f3);
                qo4Var.getClass();
                qo4Var.i.setX(A + (qo4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                qo4Var.l.setAlpha(f4);
                qo4Var.j.setAlpha(f4);
                return;
            default:
                float A2 = of4.A(f2, f3, f, f3);
                qo4Var.getClass();
                qo4Var.i.setX(A2 + (qo4Var.f.getWidth() - i));
                qo4Var.l.setAlpha(f);
                qo4Var.j.setAlpha(f);
                return;
        }
    }
}
