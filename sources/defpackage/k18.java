package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class k18 extends FrameLayout {
    public final byte a;
    public final rgb b;

    public k18(rgb rgbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = rgbVar;
                super(context);
                return;
            default:
                this.b = rgbVar;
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
                rgb rgbVar = this.b;
                Paint paint = rgbVar.l1;
                k08 k08Var = rgbVar.f1;
                paint.setAlpha((int) ((1.0f - rgbVar.n1) * k08Var.getAlpha() * 20.0f));
                RectF rectF = ol.P;
                k08Var.b(rectF);
                x18 x18Var = rgbVar.N0;
                int top = x18Var.getTop();
                float translationY = k08Var.getTranslationY() + x18Var.getTranslationY() + k08Var.getTop() + top;
                float f = rectF.left;
                v08 v08Var = rgbVar.g1;
                rectF.set(ol.S1(f, v08Var.getLeft(), rgbVar.n1), ol.S1(rectF.top + translationY, v08Var.getTop() - v08Var.getTranslationY(), rgbVar.n1), ol.S1(rectF.right, v08Var.getRight(), rgbVar.n1), ol.S1(translationY + rectF.bottom, v08Var.getBottom() - v08Var.getTranslationY(), rgbVar.n1));
                float M = ol.M(ol.V1(rgbVar.n1, 32, 16));
                Paint paint2 = rgbVar.m1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * rgbVar.n1));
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
                    rgb rgbVar = this.b;
                    if (rgbVar.o1) {
                        rgbVar.Q0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
