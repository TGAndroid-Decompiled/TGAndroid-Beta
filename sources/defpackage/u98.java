package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class u98 extends FrameLayout {
    public final byte a;
    public final ua8 b;

    public u98(ua8 ua8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ua8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        ua8 ua8Var = this.b;
        switch (b) {
            case 0:
                if (ua8Var.v2.getVisibility() == 0 && ua8Var.v2.getLayoutParams().width != (x = (int) (((ua8Var.q2.getX() + ua8Var.q2.getMeasuredWidth()) - ua8Var.v2.getX()) + gl.M(10.0f)))) {
                    ua8Var.v2.getLayoutParams().width = x;
                    ua8Var.v2.invalidate();
                    ua8Var.v2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (ua8Var.t1 && ua8Var.H0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ua8Var.H0.c()) - gl.M(6.0f), 0.0f);
                    lm lmVar = ua8Var.J0;
                    if (!ua8Var.L0) {
                        f = 0.0f;
                    }
                    float e = lmVar.e(false, f);
                    canvas.scale(e, e, ua8Var.H0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar = ua8Var.H0;
                    gnVar.C = 255;
                    gnVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (ua8Var.t1 && ua8Var.G0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ua8Var.G0.c()) - gl.M(6.0f), 0.0f);
                    lm lmVar2 = ua8Var.I0;
                    if (!ua8Var.K0) {
                        f = 0.0f;
                    }
                    float e2 = lmVar2.e(false, f);
                    canvas.scale(e2, e2, ua8Var.G0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar2 = ua8Var.G0;
                    gnVar2.C = 255;
                    gnVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        ua8 ua8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == ua8Var.H0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == ua8Var.G0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
