package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class qvb extends FrameLayout {
    public final byte a;
    public final as7 b;
    public final Object c;

    public qvb(nwb nwbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = nwbVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = nwbVar;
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
                ywc ywcVar = (ywc) this.b;
                if (view == ywcVar.A0 && ywcVar.G) {
                    int save = canvas.save();
                    canvas.concat(ywcVar.J);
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
                k7 k7Var = ((nwb) this.b).v0;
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
        as7 as7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = xtb.i3.getIntrinsicHeight();
                xtb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                xtb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((nwb) as7Var).getThemedColor(xtb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                nwb nwbVar = (nwb) as7Var;
                if (!ol.D) {
                    getLocationInWindow(iArr);
                    float translationY = nwbVar.u0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        nwbVar.u0.setTranslationY(-i);
                        nwbVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < nwbVar.R) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                grc grcVar = ((hrc) as7Var).b;
                canvas.scale(grcVar.getScaleX(), grcVar.getScaleY(), grcVar.getPivotX() + grcVar.getLeft(), grcVar.getPivotY() + grcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(grcVar.getLeft() - ol.M(2.0f), grcVar.getTop() - ol.M(2.0f), ol.M(2.0f) + grcVar.getRight(), ol.M(2.0f) + grcVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public qvb(ywc ywcVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = ywcVar;
        this.c = new et1(this, (byte) 8);
    }

    public qvb(hrc hrcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = hrcVar;
        this.c = drawable;
    }
}
