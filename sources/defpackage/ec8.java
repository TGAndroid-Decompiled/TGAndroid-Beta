package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class ec8 extends FrameLayout {
    public final byte a;
    public final dd8 b;

    public ec8(dd8 dd8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = dd8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        dd8 dd8Var = this.b;
        switch (b) {
            case 0:
                if (dd8Var.f2.getVisibility() == 0 && dd8Var.f2.getLayoutParams().width != (x = (int) (((dd8Var.a2.getX() + dd8Var.a2.getMeasuredWidth()) - dd8Var.f2.getX()) + ul.M(10.0f)))) {
                    dd8Var.f2.getLayoutParams().width = x;
                    dd8Var.f2.invalidate();
                    dd8Var.f2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (dd8Var.d1 && dd8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - dd8Var.r0.c()) - ul.M(6.0f), 0.0f);
                    zm zmVar = dd8Var.t0;
                    if (!dd8Var.v0) {
                        f = 0.0f;
                    }
                    float e = zmVar.e(false, f);
                    canvas.scale(e, e, dd8Var.r0.c() / 2.0f, ul.M(20.0f));
                    zn znVar = dd8Var.r0;
                    znVar.C = 255;
                    znVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (dd8Var.d1 && dd8Var.q0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - dd8Var.q0.c()) - ul.M(6.0f), 0.0f);
                    zm zmVar2 = dd8Var.s0;
                    if (!dd8Var.u0) {
                        f = 0.0f;
                    }
                    float e2 = zmVar2.e(false, f);
                    canvas.scale(e2, e2, dd8Var.q0.c() / 2.0f, ul.M(20.0f));
                    zn znVar2 = dd8Var.q0;
                    znVar2.C = 255;
                    znVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        dd8 dd8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == dd8Var.r0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == dd8Var.q0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
