package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class qz7 extends FrameLayout {
    public final byte a;
    public final ueb b;

    public qz7(ueb uebVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = uebVar;
                super(context);
                return;
            default:
                this.b = uebVar;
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
                ueb uebVar = this.b;
                Paint paint = uebVar.h1;
                qy7 qy7Var = uebVar.b1;
                paint.setAlpha((int) ((1.0f - uebVar.j1) * qy7Var.getAlpha() * 20.0f));
                RectF rectF = hl.P;
                qy7Var.b(rectF);
                d08 d08Var = uebVar.J0;
                int top = d08Var.getTop();
                float translationY = qy7Var.getTranslationY() + d08Var.getTranslationY() + qy7Var.getTop() + top;
                float f = rectF.left;
                bz7 bz7Var = uebVar.c1;
                rectF.set(hl.S1(f, bz7Var.getLeft(), uebVar.j1), hl.S1(rectF.top + translationY, bz7Var.getTop() - bz7Var.getTranslationY(), uebVar.j1), hl.S1(rectF.right, bz7Var.getRight(), uebVar.j1), hl.S1(translationY + rectF.bottom, bz7Var.getBottom() - bz7Var.getTranslationY(), uebVar.j1));
                float M = hl.M(hl.V1(uebVar.j1, 32, 16));
                Paint paint2 = uebVar.i1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * uebVar.j1));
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
                    ueb uebVar = this.b;
                    if (uebVar.k1) {
                        uebVar.O0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
