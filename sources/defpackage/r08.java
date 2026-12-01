package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class r08 extends FrameLayout {
    public final byte a;
    public final vfb b;

    public r08(vfb vfbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = vfbVar;
                super(context);
                return;
            default:
                this.b = vfbVar;
                setWillNotDraw(false);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.g2) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                vfb vfbVar = this.b;
                Paint paint = vfbVar.h1;
                rz7 rz7Var = vfbVar.b1;
                paint.setAlpha((int) ((1.0f - vfbVar.j1) * rz7Var.getAlpha() * 20.0f));
                RectF rectF = gl.P;
                rz7Var.b(rectF);
                e18 e18Var = vfbVar.J0;
                int top = e18Var.getTop();
                float translationY = rz7Var.getTranslationY() + e18Var.getTranslationY() + rz7Var.getTop() + top;
                float f = rectF.left;
                c08 c08Var = vfbVar.c1;
                rectF.set(gl.S1(f, c08Var.getLeft(), vfbVar.j1), gl.S1(rectF.top + translationY, c08Var.getTop() - c08Var.getTranslationY(), vfbVar.j1), gl.S1(rectF.right, c08Var.getRight(), vfbVar.j1), gl.S1(translationY + rectF.bottom, c08Var.getBottom() - c08Var.getTranslationY(), vfbVar.j1));
                float M = gl.M(gl.V1(vfbVar.j1, 32, 16));
                Paint paint2 = vfbVar.i1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * vfbVar.j1));
                canvas.drawRoundRect(rectF, M, M, paint2);
                paint2.setAlpha(alpha);
                canvas.drawRoundRect(rectF, M, M, paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    vfb vfbVar = this.b;
                    if (vfbVar.k1) {
                        vfbVar.O0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
