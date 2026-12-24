package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class lm8 extends FrameLayout {
    public final byte a;
    public final jn8 b;

    public lm8(jn8 jn8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = jn8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                if (jn8Var.j2.getVisibility() == 0 && jn8Var.j2.getLayoutParams().width != (x = (int) (((jn8Var.e2.getX() + jn8Var.e2.getMeasuredWidth()) - jn8Var.j2.getX()) + cn.M(10.0f)))) {
                    jn8Var.j2.getLayoutParams().width = x;
                    jn8Var.j2.invalidate();
                    jn8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (jn8Var.h1 && jn8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - jn8Var.v0.c()) - cn.M(6.0f), 0.0f);
                    io ioVar = jn8Var.x0;
                    if (!jn8Var.z0) {
                        f = 0.0f;
                    }
                    float f2 = ioVar.f(false, f);
                    canvas.scale(f2, f2, jn8Var.v0.c() / 2.0f, cn.M(20.0f));
                    jp jpVar = jn8Var.v0;
                    jpVar.C = 255;
                    jpVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (jn8Var.h1 && jn8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - jn8Var.u0.c()) - cn.M(6.0f), 0.0f);
                    io ioVar2 = jn8Var.w0;
                    if (!jn8Var.y0) {
                        f = 0.0f;
                    }
                    float f3 = ioVar2.f(false, f);
                    canvas.scale(f3, f3, jn8Var.u0.c() / 2.0f, cn.M(20.0f));
                    jp jpVar2 = jn8Var.u0;
                    jpVar2.C = 255;
                    jpVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        jn8 jn8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == jn8Var.v0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == jn8Var.u0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
