package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class kac extends FrameLayout {
    public final byte a;
    public final f38 b;
    public final Object c;

    public kac(hbc hbcVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = hbcVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = hbcVar;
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
                ied iedVar = (ied) this.b;
                if (view == iedVar.D0 && iedVar.J) {
                    int save = canvas.save();
                    canvas.concat(iedVar.M);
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
                m7 m7Var = ((hbc) this.b).y0;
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
        f38 f38Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = l8c.c3.getIntrinsicHeight();
                l8c.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                l8c.c3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((hbc) f38Var).getThemedColor(l8c.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                hbc hbcVar = (hbc) f38Var;
                if (!cn.D) {
                    getLocationInWindow(iArr);
                    float translationY = hbcVar.x0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        hbcVar.x0.setTranslationY(-i);
                        hbcVar.y0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < hbcVar.U) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                j8d j8dVar = ((k8d) f38Var).b;
                canvas.scale(j8dVar.getScaleX(), j8dVar.getScaleY(), j8dVar.getPivotX() + j8dVar.getLeft(), j8dVar.getPivotY() + j8dVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(j8dVar.getLeft() - cn.M(2.0f), j8dVar.getTop() - cn.M(2.0f), cn.M(2.0f) + j8dVar.getRight(), cn.M(2.0f) + j8dVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public kac(ied iedVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = iedVar;
        this.c = new gc(this, (byte) 12);
    }

    public kac(k8d k8dVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = k8dVar;
        this.c = drawable;
    }
}
