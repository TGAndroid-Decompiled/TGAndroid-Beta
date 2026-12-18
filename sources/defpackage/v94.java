package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class v94 extends FrameLayout {
    public boolean a;
    public final u94 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public v94(Context context, u94 u94Var) {
        super(context);
        this.b = u94Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof tj9)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view instanceof b4c) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u94 u94Var = this.b;
        ca4 s0 = u94Var.s0();
        if (s0 == null) {
            return false;
        }
        if (motionEvent.getPointerCount() == 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.c = false;
                s0.n = false;
                s0.r = false;
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.f = false;
                return true;
            }
            if (!this.f && actionMasked == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (this.c || cff.a(x, y, this.d, this.e) > cm.e) {
                    this.c = true;
                    s0.n = true;
                    s0.e(x - this.d, y - this.e);
                    this.d = x;
                    this.e = y;
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                s0.n = false;
                s0.r = true;
                if (!this.c) {
                    u94Var.H();
                }
                invalidate();
                return false;
            }
            return true;
        }
        s0.n = false;
        s0.r = true;
        this.c = false;
        this.f = true;
        invalidate();
        return true;
    }
}
