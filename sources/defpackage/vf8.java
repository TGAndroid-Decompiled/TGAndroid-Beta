package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class vf8 extends FrameLayout {
    public final byte a;
    public final tg8 b;

    public vf8(tg8 tg8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = tg8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        tg8 tg8Var = this.b;
        switch (b) {
            case 0:
                if (tg8Var.j2.getVisibility() == 0 && tg8Var.j2.getLayoutParams().width != (x = (int) (((tg8Var.e2.getX() + tg8Var.e2.getMeasuredWidth()) - tg8Var.j2.getX()) + nm.M(10.0f)))) {
                    tg8Var.j2.getLayoutParams().width = x;
                    tg8Var.j2.invalidate();
                    tg8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (tg8Var.h1 && tg8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - tg8Var.v0.c()) - nm.M(6.0f), 0.0f);
                    sn snVar = tg8Var.x0;
                    if (!tg8Var.z0) {
                        f = 0.0f;
                    }
                    float f2 = snVar.f(false, f);
                    canvas.scale(f2, f2, tg8Var.v0.c() / 2.0f, nm.M(20.0f));
                    uo uoVar = tg8Var.v0;
                    uoVar.C = 255;
                    uoVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (tg8Var.h1 && tg8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - tg8Var.u0.c()) - nm.M(6.0f), 0.0f);
                    sn snVar2 = tg8Var.w0;
                    if (!tg8Var.y0) {
                        f = 0.0f;
                    }
                    float f3 = snVar2.f(false, f);
                    canvas.scale(f3, f3, tg8Var.u0.c() / 2.0f, nm.M(20.0f));
                    uo uoVar2 = tg8Var.u0;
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
        tg8 tg8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == tg8Var.v0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == tg8Var.u0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
