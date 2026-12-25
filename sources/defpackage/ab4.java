package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class ab4 extends FrameLayout {
    public boolean a;
    public final za4 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public ab4(Context context, za4 za4Var) {
        super(context);
        this.b = za4Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof nk9)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view instanceof w4c) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        za4 za4Var = this.b;
        hb4 w0 = za4Var.w0();
        if (w0 == null) {
            return false;
        }
        if (motionEvent.getPointerCount() == 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.c = false;
                w0.n = false;
                w0.r = false;
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.f = false;
                return true;
            }
            if (!this.f && actionMasked == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (this.c || hgf.a(x, y, this.d, this.e) > cn.e) {
                    this.c = true;
                    w0.n = true;
                    w0.e(x - this.d, y - this.e);
                    this.d = x;
                    this.e = y;
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                w0.n = false;
                w0.r = true;
                if (!this.c) {
                    za4Var.G();
                }
                invalidate();
                return false;
            }
            return true;
        }
        w0.n = false;
        w0.r = true;
        this.c = false;
        this.f = true;
        invalidate();
        return true;
    }
}
