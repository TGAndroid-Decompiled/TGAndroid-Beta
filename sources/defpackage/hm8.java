package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class hm8 extends FrameLayout {
    public final byte a;
    public final fn8 b;

    public hm8(fn8 fn8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = fn8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                if (fn8Var.j2.getVisibility() == 0 && fn8Var.j2.getLayoutParams().width != (x = (int) (((fn8Var.e2.getX() + fn8Var.e2.getMeasuredWidth()) - fn8Var.j2.getX()) + an.M(10.0f)))) {
                    fn8Var.j2.getLayoutParams().width = x;
                    fn8Var.j2.invalidate();
                    fn8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (fn8Var.h1 && fn8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - fn8Var.v0.c()) - an.M(6.0f), 0.0f);
                    go goVar = fn8Var.x0;
                    if (!fn8Var.z0) {
                        f = 0.0f;
                    }
                    float f2 = goVar.f(false, f);
                    canvas.scale(f2, f2, fn8Var.v0.c() / 2.0f, an.M(20.0f));
                    hp hpVar = fn8Var.v0;
                    hpVar.C = 255;
                    hpVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (fn8Var.h1 && fn8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - fn8Var.u0.c()) - an.M(6.0f), 0.0f);
                    go goVar2 = fn8Var.w0;
                    if (!fn8Var.y0) {
                        f = 0.0f;
                    }
                    float f3 = goVar2.f(false, f);
                    canvas.scale(f3, f3, fn8Var.u0.c() / 2.0f, an.M(20.0f));
                    hp hpVar2 = fn8Var.u0;
                    hpVar2.C = 255;
                    hpVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == fn8Var.v0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == fn8Var.u0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
