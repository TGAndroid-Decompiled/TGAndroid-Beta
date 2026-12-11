package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class u38 extends FrameLayout {
    public final byte a;
    public final fjb b;

    public u38(fjb fjbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = fjbVar;
                super(context);
                return;
            default:
                this.b = fjbVar;
                setWillNotDraw(false);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.Q1) {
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
                fjb fjbVar = this.b;
                Paint paint = fjbVar.R0;
                t28 t28Var = fjbVar.L0;
                paint.setAlpha((int) ((1.0f - fjbVar.T0) * t28Var.getAlpha() * 20.0f));
                RectF rectF = am.P;
                t28Var.b(rectF);
                h48 h48Var = fjbVar.t0;
                int top = h48Var.getTop();
                float translationY = t28Var.getTranslationY() + h48Var.getTranslationY() + t28Var.getTop() + top;
                float f = rectF.left;
                e38 e38Var = fjbVar.M0;
                rectF.set(am.U1(f, e38Var.getLeft(), fjbVar.T0), am.U1(rectF.top + translationY, e38Var.getTop() - e38Var.getTranslationY(), fjbVar.T0), am.U1(rectF.right, e38Var.getRight(), fjbVar.T0), am.U1(translationY + rectF.bottom, e38Var.getBottom() - e38Var.getTranslationY(), fjbVar.T0));
                float M = am.M(am.X1(fjbVar.T0, 32, 16));
                Paint paint2 = fjbVar.S0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * fjbVar.T0));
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
                    fjb fjbVar = this.b;
                    if (fjbVar.U0) {
                        fjbVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
