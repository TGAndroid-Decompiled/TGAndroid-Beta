package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class rb8 extends FrameLayout {
    public final byte a;
    public final vsb b;

    public rb8(vsb vsbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = vsbVar;
                super(context);
                return;
            default:
                this.b = vsbVar;
                setWillNotDraw(false);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.U1) {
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
                vsb vsbVar = this.b;
                Paint paint = vsbVar.V0;
                pa8 pa8Var = vsbVar.P0;
                paint.setAlpha((int) ((1.0f - vsbVar.X0) * pa8Var.getAlpha() * 20.0f));
                RectF rectF = cm.P;
                pa8Var.b(rectF);
                ec8 ec8Var = vsbVar.x0;
                int top = ec8Var.getTop();
                float translationY = pa8Var.getTranslationY() + ec8Var.getTranslationY() + pa8Var.getTop() + top;
                float f = rectF.left;
                bb8 bb8Var = vsbVar.Q0;
                rectF.set(cm.U1(f, bb8Var.getLeft(), vsbVar.X0), cm.U1(rectF.top + translationY, bb8Var.getTop() - bb8Var.getTranslationY(), vsbVar.X0), cm.U1(rectF.right, bb8Var.getRight(), vsbVar.X0), cm.U1(translationY + rectF.bottom, bb8Var.getBottom() - bb8Var.getTranslationY(), vsbVar.X0));
                float M = cm.M(cm.X1(vsbVar.X0, 32, 16));
                Paint paint2 = vsbVar.W0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * vsbVar.X0));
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
                    vsb vsbVar = this.b;
                    if (vsbVar.Y0) {
                        vsbVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
