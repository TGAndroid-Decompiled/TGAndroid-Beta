package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class l18 extends FrameLayout {
    public final byte a;
    public final sgb b;

    public l18(sgb sgbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = sgbVar;
                super(context);
                return;
            default:
                this.b = sgbVar;
                setWillNotDraw(false);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.k2) {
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
                sgb sgbVar = this.b;
                Paint paint = sgbVar.l1;
                l08 l08Var = sgbVar.f1;
                paint.setAlpha((int) ((1.0f - sgbVar.n1) * l08Var.getAlpha() * 20.0f));
                RectF rectF = ol.P;
                l08Var.b(rectF);
                y18 y18Var = sgbVar.N0;
                int top = y18Var.getTop();
                float translationY = l08Var.getTranslationY() + y18Var.getTranslationY() + l08Var.getTop() + top;
                float f = rectF.left;
                w08 w08Var = sgbVar.g1;
                rectF.set(ol.S1(f, w08Var.getLeft(), sgbVar.n1), ol.S1(rectF.top + translationY, w08Var.getTop() - w08Var.getTranslationY(), sgbVar.n1), ol.S1(rectF.right, w08Var.getRight(), sgbVar.n1), ol.S1(translationY + rectF.bottom, w08Var.getBottom() - w08Var.getTranslationY(), sgbVar.n1));
                float M = ol.M(ol.V1(sgbVar.n1, 32, 16));
                Paint paint2 = sgbVar.m1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * sgbVar.n1));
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
                    sgb sgbVar = this.b;
                    if (sgbVar.o1) {
                        sgbVar.Q0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
