package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
public final class su4 extends Animation {
    public final byte a;
    public final float b;
    public final float c;
    public final int d;
    public final zu4 e;

    public su4(zu4 zu4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = zu4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        zu4 zu4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = kl4.z(f2, f3, f, f3);
                zu4Var.getClass();
                zu4Var.i.setX(z + (zu4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                zu4Var.l.setAlpha(f4);
                zu4Var.j.setAlpha(f4);
                return;
            default:
                float z2 = kl4.z(f2, f3, f, f3);
                zu4Var.getClass();
                zu4Var.i.setX(z2 + (zu4Var.f.getWidth() - i));
                zu4Var.l.setAlpha(f);
                zu4Var.j.setAlpha(f);
                return;
        }
    }
}
