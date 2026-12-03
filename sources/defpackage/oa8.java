package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class oa8 extends FrameLayout {
    public final byte a;
    public final ob8 b;

    public oa8(ob8 ob8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ob8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                if (ob8Var.z2.getVisibility() == 0 && ob8Var.z2.getLayoutParams().width != (x = (int) (((ob8Var.u2.getX() + ob8Var.u2.getMeasuredWidth()) - ob8Var.z2.getX()) + pl.M(10.0f)))) {
                    ob8Var.z2.getLayoutParams().width = x;
                    ob8Var.z2.invalidate();
                    ob8Var.z2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (ob8Var.x1 && ob8Var.L0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ob8Var.L0.c()) - pl.M(6.0f), 0.0f);
                    um umVar = ob8Var.N0;
                    if (!ob8Var.P0) {
                        f = 0.0f;
                    }
                    float e = umVar.e(false, f);
                    canvas.scale(e, e, ob8Var.L0.c() / 2.0f, pl.M(20.0f));
                    un unVar = ob8Var.L0;
                    unVar.C = 255;
                    unVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (ob8Var.x1 && ob8Var.K0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ob8Var.K0.c()) - pl.M(6.0f), 0.0f);
                    um umVar2 = ob8Var.M0;
                    if (!ob8Var.O0) {
                        f = 0.0f;
                    }
                    float e2 = umVar2.e(false, f);
                    canvas.scale(e2, e2, ob8Var.K0.c() / 2.0f, pl.M(20.0f));
                    un unVar2 = ob8Var.K0;
                    unVar2.C = 255;
                    unVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        ob8 ob8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == ob8Var.L0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == ob8Var.K0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
