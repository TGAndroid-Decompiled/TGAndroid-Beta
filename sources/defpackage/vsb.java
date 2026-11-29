package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class vsb extends FrameLayout {
    public final byte a;
    public final kp7 b;
    public final Object c;

    public vsb(stb stbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = stbVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = stbVar;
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
                ytc ytcVar = (ytc) this.b;
                if (view == ytcVar.v0 && ytcVar.G) {
                    int save = canvas.save();
                    canvas.concat(ytcVar.J);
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
                k7 k7Var = ((stb) this.b).v0;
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
                getViewTreeObserver().addOnPreDrawListener((dc) this.c);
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
                getViewTreeObserver().removeOnPreDrawListener((dc) this.c);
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
        kp7 kp7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = brb.i3.getIntrinsicHeight();
                brb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                brb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((stb) kp7Var).getThemedColor(brb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                stb stbVar = (stb) kp7Var;
                if (!hm.D) {
                    getLocationInWindow(iArr);
                    float translationY = stbVar.u0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        stbVar.u0.setTranslationY(-i);
                        stbVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < stbVar.R) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                goc gocVar = ((hoc) kp7Var).b;
                canvas.scale(gocVar.getScaleX(), gocVar.getScaleY(), gocVar.getPivotX() + gocVar.getLeft(), gocVar.getPivotY() + gocVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(gocVar.getLeft() - hm.L(2.0f), gocVar.getTop() - hm.L(2.0f), hm.L(2.0f) + gocVar.getRight(), hm.L(2.0f) + gocVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public vsb(ytc ytcVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = ytcVar;
        this.c = new dc(this, (byte) 9);
    }

    public vsb(hoc hocVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = hocVar;
        this.c = drawable;
    }
}
