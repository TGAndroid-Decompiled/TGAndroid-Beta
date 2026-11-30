package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class isb extends FrameLayout {
    public final byte a;
    public final ap7 b;
    public final Object c;

    public isb(ftb ftbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = ftbVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = ftbVar;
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
                otc otcVar = (otc) this.b;
                if (view == otcVar.v0 && otcVar.G) {
                    int save = canvas.save();
                    canvas.concat(otcVar.J);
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
                k7 k7Var = ((ftb) this.b).v0;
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
        ap7 ap7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = pqb.i3.getIntrinsicHeight();
                pqb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                pqb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((ftb) ap7Var).getThemedColor(pqb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                ftb ftbVar = (ftb) ap7Var;
                if (!gl.D) {
                    getLocationInWindow(iArr);
                    float translationY = ftbVar.u0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        ftbVar.u0.setTranslationY(-i);
                        ftbVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < ftbVar.R) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                vnc vncVar = ((wnc) ap7Var).b;
                canvas.scale(vncVar.getScaleX(), vncVar.getScaleY(), vncVar.getPivotX() + vncVar.getLeft(), vncVar.getPivotY() + vncVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(vncVar.getLeft() - gl.M(2.0f), vncVar.getTop() - gl.M(2.0f), gl.M(2.0f) + vncVar.getRight(), gl.M(2.0f) + vncVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public isb(otc otcVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = otcVar;
        this.c = new gs1(this, (byte) 7);
    }

    public isb(wnc wncVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = wncVar;
        this.c = drawable;
    }
}
