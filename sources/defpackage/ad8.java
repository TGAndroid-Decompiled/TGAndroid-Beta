package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class ad8 extends FrameLayout {
    public final byte a;
    public final zd8 b;

    public ad8(zd8 zd8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zd8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        zd8 zd8Var = this.b;
        switch (b) {
            case 0:
                if (zd8Var.f2.getVisibility() == 0 && zd8Var.f2.getLayoutParams().width != (x = (int) (((zd8Var.a2.getX() + zd8Var.a2.getMeasuredWidth()) - zd8Var.f2.getX()) + am.M(10.0f)))) {
                    zd8Var.f2.getLayoutParams().width = x;
                    zd8Var.f2.invalidate();
                    zd8Var.f2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (zd8Var.d1 && zd8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - zd8Var.r0.c()) - am.M(6.0f), 0.0f);
                    fn fnVar = zd8Var.t0;
                    if (!zd8Var.v0) {
                        f = 0.0f;
                    }
                    float e = fnVar.e(false, f);
                    canvas.scale(e, e, zd8Var.r0.c() / 2.0f, am.M(20.0f));
                    ho hoVar = zd8Var.r0;
                    hoVar.C = 255;
                    hoVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (zd8Var.d1 && zd8Var.q0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - zd8Var.q0.c()) - am.M(6.0f), 0.0f);
                    fn fnVar2 = zd8Var.s0;
                    if (!zd8Var.u0) {
                        f = 0.0f;
                    }
                    float e2 = fnVar2.e(false, f);
                    canvas.scale(e2, e2, zd8Var.q0.c() / 2.0f, am.M(20.0f));
                    ho hoVar2 = zd8Var.q0;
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
        zd8 zd8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == zd8Var.r0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == zd8Var.q0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
