package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class i8c extends FrameLayout {
    public final byte a;
    public final r18 b;
    public final Object c;

    public i8c(f9c f9cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = f9cVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = f9cVar;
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
                vbd vbdVar = (vbd) this.b;
                if (view == vbdVar.D0 && vbdVar.J) {
                    int save = canvas.save();
                    canvas.concat(vbdVar.M);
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
                m7 m7Var = ((f9c) this.b).y0;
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
        r18 r18Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = j6c.c3.getIntrinsicHeight();
                j6c.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                j6c.c3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((f9c) r18Var).getThemedColor(j6c.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                f9c f9cVar = (f9c) r18Var;
                if (!cm.D) {
                    getLocationInWindow(iArr);
                    float translationY = f9cVar.x0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        f9cVar.x0.setTranslationY(-i);
                        f9cVar.y0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < f9cVar.U) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                z5d z5dVar = ((a6d) r18Var).b;
                canvas.scale(z5dVar.getScaleX(), z5dVar.getScaleY(), z5dVar.getPivotX() + z5dVar.getLeft(), z5dVar.getPivotY() + z5dVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(z5dVar.getLeft() - cm.M(2.0f), z5dVar.getTop() - cm.M(2.0f), cm.M(2.0f) + z5dVar.getRight(), cm.M(2.0f) + z5dVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public i8c(vbd vbdVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = vbdVar;
        this.c = new od(this, (byte) 10);
    }

    public i8c(a6d a6dVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = a6dVar;
        this.c = drawable;
    }
}
