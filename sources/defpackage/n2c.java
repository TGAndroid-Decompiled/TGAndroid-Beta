package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
public final class n2c extends FrameLayout {
    public final byte a;
    public final tw7 b;
    public final Object c;

    public n2c(k3c k3cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = k3cVar;
                super(context);
                this.c = new int[2];
                return;
            default:
                this.b = k3cVar;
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
                s4d s4dVar = (s4d) this.b;
                if (view == s4dVar.A0 && s4dVar.G) {
                    int save = canvas.save();
                    canvas.concat(s4dVar.J);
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
                m7 m7Var = ((k3c) this.b).v0;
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
        tw7 tw7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = p0c.c3.getIntrinsicHeight();
                p0c.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                p0c.c3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((k3c) tw7Var).getThemedColor(p0c.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 1:
                int[] iArr = (int[]) obj;
                k3c k3cVar = (k3c) tw7Var;
                if (!bm.D) {
                    getLocationInWindow(iArr);
                    float translationY = k3cVar.u0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        k3cVar.u0.setTranslationY(-i);
                        k3cVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < k3cVar.R) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                canvas.save();
                xyc xycVar = ((yyc) tw7Var).b;
                canvas.scale(xycVar.getScaleX(), xycVar.getScaleY(), xycVar.getPivotX() + xycVar.getLeft(), xycVar.getPivotY() + xycVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(xycVar.getLeft() - bm.M(2.0f), xycVar.getTop() - bm.M(2.0f), bm.M(2.0f) + xycVar.getRight(), bm.M(2.0f) + xycVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public n2c(s4d s4dVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = s4dVar;
        this.c = new nd(this, (byte) 10);
    }

    public n2c(yyc yycVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = yycVar;
        this.c = drawable;
    }
}
