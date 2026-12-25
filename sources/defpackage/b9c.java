package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class b9c extends FrameLayout {
    public final byte a;
    public final r28 b;
    public final Object c;

    public b9c(y9c y9cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = y9cVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = y9cVar;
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
                ycd ycdVar = (ycd) this.b;
                if (view == ycdVar.D0 && ycdVar.J) {
                    int save = canvas.save();
                    canvas.concat(ycdVar.M);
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
                m7 m7Var = ((y9c) this.b).y0;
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
        r28 r28Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = d7c.c3.getIntrinsicHeight();
                d7c.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                d7c.c3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((y9c) r28Var).getThemedColor(d7c.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                y9c y9cVar = (y9c) r28Var;
                if (!cn.D) {
                    getLocationInWindow(iArr);
                    float translationY = y9cVar.x0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        y9cVar.x0.setTranslationY(-i);
                        y9cVar.y0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < y9cVar.U) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                y6d y6dVar = ((z6d) r28Var).b;
                canvas.scale(y6dVar.getScaleX(), y6dVar.getScaleY(), y6dVar.getPivotX() + y6dVar.getLeft(), y6dVar.getPivotY() + y6dVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(y6dVar.getLeft() - cn.M(2.0f), y6dVar.getTop() - cn.M(2.0f), cn.M(2.0f) + y6dVar.getRight(), cn.M(2.0f) + y6dVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public b9c(ycd ycdVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = ycdVar;
        this.c = new gc(this, (byte) 12);
    }

    public b9c(z6d z6dVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = z6dVar;
        this.c = drawable;
    }
}
