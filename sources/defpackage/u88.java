package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class u88 extends FrameLayout {
    public final byte a;
    public final t98 b;

    public u88(t98 t98Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = t98Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        t98 t98Var = this.b;
        switch (b) {
            case 0:
                if (t98Var.v2.getVisibility() == 0 && t98Var.v2.getLayoutParams().width != (x = (int) (((t98Var.q2.getX() + t98Var.q2.getMeasuredWidth()) - t98Var.v2.getX()) + hl.M(10.0f)))) {
                    t98Var.v2.getLayoutParams().width = x;
                    t98Var.v2.invalidate();
                    t98Var.v2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (t98Var.t1 && t98Var.H0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - t98Var.H0.c()) - hl.M(6.0f), 0.0f);
                    mm mmVar = t98Var.J0;
                    if (!t98Var.L0) {
                        f = 0.0f;
                    }
                    float e = mmVar.e(false, f);
                    canvas.scale(e, e, t98Var.H0.c() / 2.0f, hl.M(20.0f));
                    hn hnVar = t98Var.H0;
                    hnVar.C = 255;
                    hnVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (t98Var.t1 && t98Var.G0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - t98Var.G0.c()) - hl.M(6.0f), 0.0f);
                    mm mmVar2 = t98Var.I0;
                    if (!t98Var.K0) {
                        f = 0.0f;
                    }
                    float e2 = mmVar2.e(false, f);
                    canvas.scale(e2, e2, t98Var.G0.c() / 2.0f, hl.M(20.0f));
                    hn hnVar2 = t98Var.G0;
                    hnVar2.C = 255;
                    hnVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        t98 t98Var = this.b;
        switch (b) {
            case 1:
                if (drawable == t98Var.H0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == t98Var.G0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
