package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;
public final class lp4 extends Animation {
    public final byte a;
    public final int b;
    public final int c;
    public final float d;
    public final tp4 e;

    public lp4(tp4 tp4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = tp4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        tp4 tp4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = tp4Var.f;
                tp4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (tp4Var.M) {
                    RelativeLayout relativeLayout2 = tp4Var.f;
                    relativeLayout2.setY(f2 - relativeLayout2.getHeight());
                    tp4Var.g();
                    return;
                }
                return;
            case 1:
                RelativeLayout relativeLayout3 = tp4Var.f;
                tp4.l(relativeLayout3, ((int) (f * (i2 - i))) + i, relativeLayout3.getLayoutParams().height);
                RelativeLayout relativeLayout4 = tp4Var.f;
                relativeLayout4.setX(f2 - relativeLayout4.getWidth());
                tp4Var.g.setX(relativeLayout4.getWidth() - i);
                tp4Var.h.setX(relativeLayout4.getWidth() - i2);
                return;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout5 = tp4Var.f;
                tp4.l(relativeLayout5, relativeLayout5.getLayoutParams().width, i4 + i);
                if (tp4Var.M) {
                    RelativeLayout relativeLayout6 = tp4Var.f;
                    relativeLayout6.setY(f2 - (relativeLayout6.getHeight() - i));
                    tp4Var.g();
                    return;
                }
                return;
            default:
                RelativeLayout relativeLayout7 = tp4Var.f;
                tp4.l(relativeLayout7, ((int) (f * (i2 - i))) + i, relativeLayout7.getLayoutParams().height);
                RelativeLayout relativeLayout8 = tp4Var.f;
                relativeLayout8.setX(f2 - relativeLayout8.getWidth());
                tp4Var.g.setX(relativeLayout8.getWidth() - i2);
                tp4Var.h.setX(relativeLayout8.getWidth() - i);
                return;
        }
    }

    public lp4(tp4 tp4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = tp4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
