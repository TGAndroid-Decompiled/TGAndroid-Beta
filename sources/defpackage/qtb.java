package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class qtb extends FrameLayout {
    public final byte a;
    public final hq7 b;
    public final Object c;

    public qtb(nub nubVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = nubVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = nubVar;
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
                zuc zucVar = (zuc) this.b;
                if (view == zucVar.A0 && zucVar.G) {
                    int save = canvas.save();
                    canvas.concat(zucVar.J);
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
                k7 k7Var = ((nub) this.b).v0;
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
                getViewTreeObserver().addOnPreDrawListener((gs1) this.c);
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
                getViewTreeObserver().removeOnPreDrawListener((gs1) this.c);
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
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = xrb.i3.getIntrinsicHeight();
                xrb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                xrb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((nub) hq7Var).getThemedColor(xrb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                nub nubVar = (nub) hq7Var;
                if (!hl.D) {
                    getLocationInWindow(iArr);
                    float translationY = nubVar.u0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        nubVar.u0.setTranslationY(-i);
                        nubVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < nubVar.R) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                epc epcVar = ((fpc) hq7Var).b;
                canvas.scale(epcVar.getScaleX(), epcVar.getScaleY(), epcVar.getPivotX() + epcVar.getLeft(), epcVar.getPivotY() + epcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(epcVar.getLeft() - hl.M(2.0f), epcVar.getTop() - hl.M(2.0f), hl.M(2.0f) + epcVar.getRight(), hl.M(2.0f) + epcVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public qtb(zuc zucVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = zucVar;
        this.c = new gs1(this, (byte) 7);
    }

    public qtb(fpc fpcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = fpcVar;
        this.c = drawable;
    }
}
