package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class s28 extends FrameLayout {
    public final byte a;
    public final fib b;

    public s28(fib fibVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = fibVar;
                super(context);
                return;
            default:
                this.b = fibVar;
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
                fib fibVar = this.b;
                Paint paint = fibVar.l1;
                s18 s18Var = fibVar.f1;
                paint.setAlpha((int) ((1.0f - fibVar.n1) * s18Var.getAlpha() * 20.0f));
                RectF rectF = pl.P;
                s18Var.b(rectF);
                f38 f38Var = fibVar.N0;
                int top = f38Var.getTop();
                float translationY = s18Var.getTranslationY() + f38Var.getTranslationY() + s18Var.getTop() + top;
                float f = rectF.left;
                d28 d28Var = fibVar.g1;
                rectF.set(pl.T1(f, d28Var.getLeft(), fibVar.n1), pl.T1(rectF.top + translationY, d28Var.getTop() - d28Var.getTranslationY(), fibVar.n1), pl.T1(rectF.right, d28Var.getRight(), fibVar.n1), pl.T1(translationY + rectF.bottom, d28Var.getBottom() - d28Var.getTranslationY(), fibVar.n1));
                float M = pl.M(pl.W1(fibVar.n1, 32, 16));
                Paint paint2 = fibVar.m1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * fibVar.n1));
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
                    fib fibVar = this.b;
                    if (fibVar.o1) {
                        fibVar.Q0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
