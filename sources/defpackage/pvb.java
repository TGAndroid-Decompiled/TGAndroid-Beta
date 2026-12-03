package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class pvb extends FrameLayout {
    public final byte a;
    public final zr7 b;
    public final Object c;

    public pvb(mwb mwbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = mwbVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = mwbVar;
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
                xwc xwcVar = (xwc) this.b;
                if (view == xwcVar.A0 && xwcVar.G) {
                    int save = canvas.save();
                    canvas.concat(xwcVar.J);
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
                k7 k7Var = ((mwb) this.b).v0;
                if (k7Var != null) {
                    k7Var.invalidate();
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
                getViewTreeObserver().addOnPreDrawListener((et1) this.c);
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
                getViewTreeObserver().removeOnPreDrawListener((et1) this.c);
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
        zr7 zr7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = wtb.i3.getIntrinsicHeight();
                wtb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                wtb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((mwb) zr7Var).getThemedColor(wtb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                mwb mwbVar = (mwb) zr7Var;
                if (!ol.D) {
                    getLocationInWindow(iArr);
                    float translationY = mwbVar.u0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        mwbVar.u0.setTranslationY(-i);
                        mwbVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < mwbVar.R) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                frc frcVar = ((grc) zr7Var).b;
                canvas.scale(frcVar.getScaleX(), frcVar.getScaleY(), frcVar.getPivotX() + frcVar.getLeft(), frcVar.getPivotY() + frcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(frcVar.getLeft() - ol.M(2.0f), frcVar.getTop() - ol.M(2.0f), ol.M(2.0f) + frcVar.getRight(), ol.M(2.0f) + frcVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public pvb(xwc xwcVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = xwcVar;
        this.c = new et1(this, (byte) 8);
    }

    public pvb(grc grcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = grcVar;
        this.c = drawable;
    }
}
