package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class v08 extends FrameLayout {
    public final byte a;
    public final zfb b;

    public v08(zfb zfbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = zfbVar;
                super(context);
                return;
            default:
                this.b = zfbVar;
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
                zfb zfbVar = this.b;
                Paint paint = zfbVar.h1;
                vz7 vz7Var = zfbVar.b1;
                paint.setAlpha((int) ((1.0f - zfbVar.j1) * vz7Var.getAlpha() * 20.0f));
                RectF rectF = gl.P;
                vz7Var.b(rectF);
                i18 i18Var = zfbVar.J0;
                int top = i18Var.getTop();
                float translationY = vz7Var.getTranslationY() + i18Var.getTranslationY() + vz7Var.getTop() + top;
                float f = rectF.left;
                g08 g08Var = zfbVar.c1;
                rectF.set(gl.S1(f, g08Var.getLeft(), zfbVar.j1), gl.S1(rectF.top + translationY, g08Var.getTop() - g08Var.getTranslationY(), zfbVar.j1), gl.S1(rectF.right, g08Var.getRight(), zfbVar.j1), gl.S1(translationY + rectF.bottom, g08Var.getBottom() - g08Var.getTranslationY(), zfbVar.j1));
                float M = gl.M(gl.V1(zfbVar.j1, 32, 16));
                Paint paint2 = zfbVar.i1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * zfbVar.j1));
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
                    zfb zfbVar = this.b;
                    if (zfbVar.k1) {
                        zfbVar.O0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
