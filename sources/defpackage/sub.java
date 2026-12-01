package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class sub extends FrameLayout {
    public final byte a;
    public final gr7 b;
    public final Object c;

    public sub(pvb pvbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = pvbVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = pvbVar;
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
                zvc zvcVar = (zvc) this.b;
                if (view == zvcVar.A0 && zvcVar.G) {
                    int save = canvas.save();
                    canvas.concat(zvcVar.J);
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
                k7 k7Var = ((pvb) this.b).v0;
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
                getViewTreeObserver().addOnPreDrawListener((rs1) this.c);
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
                getViewTreeObserver().removeOnPreDrawListener((rs1) this.c);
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
        gr7 gr7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = zsb.i3.getIntrinsicHeight();
                zsb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                zsb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((pvb) gr7Var).getThemedColor(zsb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                pvb pvbVar = (pvb) gr7Var;
                if (!gl.D) {
                    getLocationInWindow(iArr);
                    float translationY = pvbVar.u0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        pvbVar.u0.setTranslationY(-i);
                        pvbVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < pvbVar.R) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                fqc fqcVar = ((gqc) gr7Var).b;
                canvas.scale(fqcVar.getScaleX(), fqcVar.getScaleY(), fqcVar.getPivotX() + fqcVar.getLeft(), fqcVar.getPivotY() + fqcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(fqcVar.getLeft() - gl.M(2.0f), fqcVar.getTop() - gl.M(2.0f), gl.M(2.0f) + fqcVar.getRight(), gl.M(2.0f) + fqcVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public sub(zvc zvcVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = zvcVar;
        this.c = new rs1(this, (byte) 8);
    }

    public sub(gqc gqcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = gqcVar;
        this.c = drawable;
    }
}
