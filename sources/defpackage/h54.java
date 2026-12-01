package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class h54 extends FrameLayout {
    public boolean a;
    public final g54 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public h54(Context context, g54 g54Var) {
        super(context);
        this.b = g54Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof g89)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view instanceof sqb) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        g54 g54Var = this.b;
        o54 E = g54Var.E();
        if (E == null) {
            return false;
        }
        if (motionEvent.getPointerCount() == 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.c = false;
                E.n = false;
                E.r = false;
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.f = false;
                return true;
            }
            if (!this.f && actionMasked == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (this.c || wye.a(x, y, this.d, this.e) > gl.e) {
                    this.c = true;
                    E.n = true;
                    E.e(x - this.d, y - this.e);
                    this.d = x;
                    this.e = y;
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                E.n = false;
                E.r = true;
                if (!this.c) {
                    g54Var.h();
                }
                invalidate();
                return false;
            }
            return true;
        }
        E.n = false;
        E.r = true;
        this.c = false;
        this.f = true;
        invalidate();
        return true;
    }
}
