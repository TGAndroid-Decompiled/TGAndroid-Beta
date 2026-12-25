package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class ll8 extends FrameLayout {
    public final byte a;
    public final jm8 b;

    public ll8(jm8 jm8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = jm8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                if (jm8Var.j2.getVisibility() == 0 && jm8Var.j2.getLayoutParams().width != (x = (int) (((jm8Var.e2.getX() + jm8Var.e2.getMeasuredWidth()) - jm8Var.j2.getX()) + cn.M(10.0f)))) {
                    jm8Var.j2.getLayoutParams().width = x;
                    jm8Var.j2.invalidate();
                    jm8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (jm8Var.h1 && jm8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - jm8Var.v0.c()) - cn.M(6.0f), 0.0f);
                    io ioVar = jm8Var.x0;
                    if (!jm8Var.z0) {
                        f = 0.0f;
                    }
                    float f2 = ioVar.f(false, f);
                    canvas.scale(f2, f2, jm8Var.v0.c() / 2.0f, cn.M(20.0f));
                    jp jpVar = jm8Var.v0;
                    jpVar.C = 255;
                    jpVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (jm8Var.h1 && jm8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - jm8Var.u0.c()) - cn.M(6.0f), 0.0f);
                    io ioVar2 = jm8Var.w0;
                    if (!jm8Var.y0) {
                        f = 0.0f;
                    }
                    float f3 = ioVar2.f(false, f);
                    canvas.scale(f3, f3, jm8Var.u0.c() / 2.0f, cn.M(20.0f));
                    jp jpVar2 = jm8Var.u0;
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
        jm8 jm8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == jm8Var.v0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == jm8Var.u0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
