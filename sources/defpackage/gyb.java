package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class gyb extends FrameLayout {
    public final byte a;
    public final zu7 b;
    public final Object c;

    public gyb(dzb dzbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = dzbVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = dzbVar;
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
                ozc ozcVar = (ozc) this.b;
                if (view == ozcVar.A0 && ozcVar.G) {
                    int save = canvas.save();
                    canvas.concat(ozcVar.J);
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
                m7 m7Var = ((dzb) this.b).v0;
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
                getViewTreeObserver().addOnPreDrawListener((nd) this.c);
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
                getViewTreeObserver().removeOnPreDrawListener((nd) this.c);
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
        zu7 zu7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = nwb.i3.getIntrinsicHeight();
                nwb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                nwb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((dzb) zu7Var).getThemedColor(nwb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                dzb dzbVar = (dzb) zu7Var;
                if (!bm.D) {
                    getLocationInWindow(iArr);
                    float translationY = dzbVar.u0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        dzbVar.u0.setTranslationY(-i);
                        dzbVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < dzbVar.R) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                utc utcVar = ((vtc) zu7Var).b;
                canvas.scale(utcVar.getScaleX(), utcVar.getScaleY(), utcVar.getPivotX() + utcVar.getLeft(), utcVar.getPivotY() + utcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(utcVar.getLeft() - bm.M(2.0f), utcVar.getTop() - bm.M(2.0f), bm.M(2.0f) + utcVar.getRight(), bm.M(2.0f) + utcVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public gyb(ozc ozcVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = ozcVar;
        this.c = new nd(this, (byte) 10);
    }

    public gyb(vtc vtcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = vtcVar;
        this.c = drawable;
    }
}
