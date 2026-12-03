package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class na8 extends FrameLayout {
    public final byte a;
    public final nb8 b;

    public na8(nb8 nb8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = nb8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        nb8 nb8Var = this.b;
        switch (b) {
            case 0:
                if (nb8Var.z2.getVisibility() == 0 && nb8Var.z2.getLayoutParams().width != (x = (int) (((nb8Var.u2.getX() + nb8Var.u2.getMeasuredWidth()) - nb8Var.z2.getX()) + ol.M(10.0f)))) {
                    nb8Var.z2.getLayoutParams().width = x;
                    nb8Var.z2.invalidate();
                    nb8Var.z2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (nb8Var.x1 && nb8Var.L0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - nb8Var.L0.c()) - ol.M(6.0f), 0.0f);
                    tm tmVar = nb8Var.N0;
                    if (!nb8Var.P0) {
                        f = 0.0f;
                    }
                    float e = tmVar.e(false, f);
                    canvas.scale(e, e, nb8Var.L0.c() / 2.0f, ol.M(20.0f));
                    tn tnVar = nb8Var.L0;
                    tnVar.C = 255;
                    tnVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (nb8Var.x1 && nb8Var.K0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - nb8Var.K0.c()) - ol.M(6.0f), 0.0f);
                    tm tmVar2 = nb8Var.M0;
                    if (!nb8Var.O0) {
                        f = 0.0f;
                    }
                    float e2 = tmVar2.e(false, f);
                    canvas.scale(e2, e2, nb8Var.K0.c() / 2.0f, ol.M(20.0f));
                    tn tnVar2 = nb8Var.K0;
                    tnVar2.C = 255;
                    tnVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        nb8 nb8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == nb8Var.L0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == nb8Var.K0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
