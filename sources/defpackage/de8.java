package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class de8 extends FrameLayout {
    public final byte a;
    public final bf8 b;

    public de8(bf8 bf8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = bf8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                if (bf8Var.j2.getVisibility() == 0 && bf8Var.j2.getLayoutParams().width != (x = (int) (((bf8Var.e2.getX() + bf8Var.e2.getMeasuredWidth()) - bf8Var.j2.getX()) + nm.M(10.0f)))) {
                    bf8Var.j2.getLayoutParams().width = x;
                    bf8Var.j2.invalidate();
                    bf8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (bf8Var.h1 && bf8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - bf8Var.v0.c()) - nm.M(6.0f), 0.0f);
                    sn snVar = bf8Var.x0;
                    if (!bf8Var.z0) {
                        f = 0.0f;
                    }
                    float f2 = snVar.f(false, f);
                    canvas.scale(f2, f2, bf8Var.v0.c() / 2.0f, nm.M(20.0f));
                    uo uoVar = bf8Var.v0;
                    uoVar.C = 255;
                    uoVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (bf8Var.h1 && bf8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - bf8Var.u0.c()) - nm.M(6.0f), 0.0f);
                    sn snVar2 = bf8Var.w0;
                    if (!bf8Var.y0) {
                        f = 0.0f;
                    }
                    float f3 = snVar2.f(false, f);
                    canvas.scale(f3, f3, bf8Var.u0.c() / 2.0f, nm.M(20.0f));
                    uo uoVar2 = bf8Var.u0;
                    uoVar2.C = 255;
                    uoVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == bf8Var.v0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == bf8Var.u0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
