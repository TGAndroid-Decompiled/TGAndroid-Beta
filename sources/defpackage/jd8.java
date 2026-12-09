package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class jd8 extends FrameLayout {
    public final byte a;
    public final ie8 b;

    public jd8(ie8 ie8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ie8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        ie8 ie8Var = this.b;
        switch (b) {
            case 0:
                if (ie8Var.f2.getVisibility() == 0 && ie8Var.f2.getLayoutParams().width != (x = (int) (((ie8Var.a2.getX() + ie8Var.a2.getMeasuredWidth()) - ie8Var.f2.getX()) + bm.M(10.0f)))) {
                    ie8Var.f2.getLayoutParams().width = x;
                    ie8Var.f2.invalidate();
                    ie8Var.f2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (ie8Var.d1 && ie8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ie8Var.r0.c()) - bm.M(6.0f), 0.0f);
                    gn gnVar = ie8Var.t0;
                    if (!ie8Var.v0) {
                        f = 0.0f;
                    }
                    float e = gnVar.e(false, f);
                    canvas.scale(e, e, ie8Var.r0.c() / 2.0f, bm.M(20.0f));
                    ho hoVar = ie8Var.r0;
                    hoVar.C = 255;
                    hoVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (ie8Var.d1 && ie8Var.q0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ie8Var.q0.c()) - bm.M(6.0f), 0.0f);
                    gn gnVar2 = ie8Var.s0;
                    if (!ie8Var.u0) {
                        f = 0.0f;
                    }
                    float e2 = gnVar2.e(false, f);
                    canvas.scale(e2, e2, ie8Var.q0.c() / 2.0f, bm.M(20.0f));
                    ho hoVar2 = ie8Var.q0;
                    hoVar2.C = 255;
                    hoVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        ie8 ie8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == ie8Var.r0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == ie8Var.q0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
