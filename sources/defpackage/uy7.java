package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class uy7 extends FrameLayout {
    public final byte a;
    public final wdb b;

    public uy7(wdb wdbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = wdbVar;
                super(context);
                return;
            default:
                this.b = wdbVar;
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
                wdb wdbVar = this.b;
                Paint paint = wdbVar.h1;
                ux7 ux7Var = wdbVar.b1;
                paint.setAlpha((int) ((1.0f - wdbVar.j1) * ux7Var.getAlpha() * 20.0f));
                RectF rectF = hm.P;
                ux7Var.b(rectF);
                iz7 iz7Var = wdbVar.J0;
                int top = iz7Var.getTop();
                float translationY = ux7Var.getTranslationY() + iz7Var.getTranslationY() + ux7Var.getTop() + top;
                float f = rectF.left;
                fy7 fy7Var = wdbVar.c1;
                rectF.set(hm.R1(f, fy7Var.getLeft(), wdbVar.j1), hm.R1(rectF.top + translationY, fy7Var.getTop() - fy7Var.getTranslationY(), wdbVar.j1), hm.R1(rectF.right, fy7Var.getRight(), wdbVar.j1), hm.R1(translationY + rectF.bottom, fy7Var.getBottom() - fy7Var.getTranslationY(), wdbVar.j1));
                float L = hm.L(hm.U1(wdbVar.j1, 32, 16));
                Paint paint2 = wdbVar.i1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * wdbVar.j1));
                canvas.drawRoundRect(rectF, L, L, paint2);
                paint2.setAlpha(alpha);
                canvas.drawRoundRect(rectF, L, L, paint);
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
                    wdb wdbVar = this.b;
                    if (wdbVar.k1) {
                        wdbVar.O0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
