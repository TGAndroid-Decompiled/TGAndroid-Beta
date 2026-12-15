package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class d58 extends FrameLayout {
    public final byte a;
    public final dlb b;

    public d58(dlb dlbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = dlbVar;
                super(context);
                return;
            default:
                this.b = dlbVar;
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
                dlb dlbVar = this.b;
                Paint paint = dlbVar.S0;
                c48 c48Var = dlbVar.M0;
                paint.setAlpha((int) ((1.0f - dlbVar.U0) * c48Var.getAlpha() * 20.0f));
                RectF rectF = bm.P;
                c48Var.b(rectF);
                q58 q58Var = dlbVar.u0;
                int top = q58Var.getTop();
                float translationY = c48Var.getTranslationY() + q58Var.getTranslationY() + c48Var.getTop() + top;
                float f = rectF.left;
                o48 o48Var = dlbVar.N0;
                rectF.set(bm.U1(f, o48Var.getLeft(), dlbVar.U0), bm.U1(rectF.top + translationY, o48Var.getTop() - o48Var.getTranslationY(), dlbVar.U0), bm.U1(rectF.right, o48Var.getRight(), dlbVar.U0), bm.U1(translationY + rectF.bottom, o48Var.getBottom() - o48Var.getTranslationY(), dlbVar.U0));
                float M = bm.M(bm.X1(dlbVar.U0, 32, 16));
                Paint paint2 = dlbVar.T0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * dlbVar.U0));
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
                    dlb dlbVar = this.b;
                    if (dlbVar.V0) {
                        dlbVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
