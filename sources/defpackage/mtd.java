package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class mtd extends FrameLayout {
    public final byte a;
    public final a38 b;
    public final Object c;

    public mtd(jud judVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = judVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = judVar;
                this.c = new Paint();
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 3:
                pxe pxeVar = (pxe) this.b;
                if (view == pxeVar.D0 && pxeVar.J) {
                    int save = canvas.save();
                    canvas.concat(pxeVar.M);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restoreToCount(save);
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 1:
                super.invalidate();
                m7 m7Var = ((jud) this.b).y0;
                if (m7Var != null) {
                    m7Var.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 3:
                super.onAttachedToWindow();
                getViewTreeObserver().addOnPreDrawListener((gc) this.c);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 3:
                getViewTreeObserver().removeOnPreDrawListener((gc) this.c);
                super.onDetachedFromWindow();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        a38 a38Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = ord.c3.getIntrinsicHeight();
                ord.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                ord.c3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((jud) a38Var).getThemedColor(ord.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                jud judVar = (jud) a38Var;
                if (!an.D) {
                    getLocationInWindow(iArr);
                    float translationY = judVar.x0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        judVar.x0.setTranslationY(-i);
                        judVar.y0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < judVar.U) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                rre rreVar = ((sre) a38Var).b;
                canvas.scale(rreVar.getScaleX(), rreVar.getScaleY(), rreVar.getPivotX() + rreVar.getLeft(), rreVar.getPivotY() + rreVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(rreVar.getLeft() - an.M(2.0f), rreVar.getTop() - an.M(2.0f), an.M(2.0f) + rreVar.getRight(), an.M(2.0f) + rreVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public mtd(pxe pxeVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = pxeVar;
        this.c = new gc(this, (byte) 12);
    }

    public mtd(sre sreVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = sreVar;
        this.c = drawable;
    }
}
