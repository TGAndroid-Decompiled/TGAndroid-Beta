package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class a58 extends FrameLayout {
    public final byte a;
    public final ykb b;

    public a58(ykb ykbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = ykbVar;
                super(context);
                return;
            default:
                this.b = ykbVar;
                setWillNotDraw(false);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.R1) {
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
                ykb ykbVar = this.b;
                Paint paint = ykbVar.S0;
                z38 z38Var = ykbVar.M0;
                paint.setAlpha((int) ((1.0f - ykbVar.U0) * z38Var.getAlpha() * 20.0f));
                RectF rectF = bm.P;
                z38Var.b(rectF);
                n58 n58Var = ykbVar.u0;
                int top = n58Var.getTop();
                float translationY = z38Var.getTranslationY() + n58Var.getTranslationY() + z38Var.getTop() + top;
                float f = rectF.left;
                l48 l48Var = ykbVar.N0;
                rectF.set(bm.U1(f, l48Var.getLeft(), ykbVar.U0), bm.U1(rectF.top + translationY, l48Var.getTop() - l48Var.getTranslationY(), ykbVar.U0), bm.U1(rectF.right, l48Var.getRight(), ykbVar.U0), bm.U1(translationY + rectF.bottom, l48Var.getBottom() - l48Var.getTranslationY(), ykbVar.U0));
                float M = bm.M(bm.X1(ykbVar.U0, 32, 16));
                Paint paint2 = ykbVar.T0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * ykbVar.U0));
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
                    ykb ykbVar = this.b;
                    if (ykbVar.V0) {
                        ykbVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
