package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class jy7 extends FrameLayout {
    public final byte a;
    public final ndb b;

    public jy7(ndb ndbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = ndbVar;
                super(context);
                return;
            default:
                this.b = ndbVar;
                setWillNotDraw(false);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.a2) {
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
                ndb ndbVar = this.b;
                Paint paint = ndbVar.b1;
                jx7 jx7Var = ndbVar.V0;
                paint.setAlpha((int) ((1.0f - ndbVar.d1) * jx7Var.getAlpha() * 20.0f));
                RectF rectF = gl.P;
                jx7Var.b(rectF);
                wy7 wy7Var = ndbVar.D0;
                int top = wy7Var.getTop();
                float translationY = jx7Var.getTranslationY() + wy7Var.getTranslationY() + jx7Var.getTop() + top;
                float f = rectF.left;
                ux7 ux7Var = ndbVar.W0;
                rectF.set(gl.S1(f, ux7Var.getLeft(), ndbVar.d1), gl.S1(rectF.top + translationY, ux7Var.getTop() - ux7Var.getTranslationY(), ndbVar.d1), gl.S1(rectF.right, ux7Var.getRight(), ndbVar.d1), gl.S1(translationY + rectF.bottom, ux7Var.getBottom() - ux7Var.getTranslationY(), ndbVar.d1));
                float M = gl.M(gl.V1(ndbVar.d1, 32, 16));
                Paint paint2 = ndbVar.c1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * ndbVar.d1));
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
                    ndb ndbVar = this.b;
                    if (ndbVar.e1) {
                        ndbVar.O0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
