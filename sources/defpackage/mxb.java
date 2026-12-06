package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class mxb extends FrameLayout {
    public final byte a;
    public final ut7 b;
    public final Object c;

    public mxb(jyb jybVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = jybVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = jybVar;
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
                wyc wycVar = (wyc) this.b;
                if (view == wycVar.A0 && wycVar.G) {
                    int save = canvas.save();
                    canvas.concat(wycVar.J);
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
                m7 m7Var = ((jyb) this.b).v0;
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
                getViewTreeObserver().addOnPreDrawListener((od) this.c);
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
                getViewTreeObserver().removeOnPreDrawListener((od) this.c);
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
        ut7 ut7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = svb.i3.getIntrinsicHeight();
                svb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                svb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((jyb) ut7Var).getThemedColor(svb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                jyb jybVar = (jyb) ut7Var;
                if (!ul.D) {
                    getLocationInWindow(iArr);
                    float translationY = jybVar.u0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        jybVar.u0.setTranslationY(-i);
                        jybVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < jybVar.R) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                ctc ctcVar = ((dtc) ut7Var).b;
                canvas.scale(ctcVar.getScaleX(), ctcVar.getScaleY(), ctcVar.getPivotX() + ctcVar.getLeft(), ctcVar.getPivotY() + ctcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(ctcVar.getLeft() - ul.M(2.0f), ctcVar.getTop() - ul.M(2.0f), ul.M(2.0f) + ctcVar.getRight(), ul.M(2.0f) + ctcVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public mxb(wyc wycVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = wycVar;
        this.c = new od(this, (byte) 9);
    }

    public mxb(dtc dtcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = dtcVar;
        this.c = drawable;
    }
}
