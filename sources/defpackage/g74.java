package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class g74 extends FrameLayout {
    public boolean a;
    public final f74 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public g74(Context context, f74 f74Var) {
        super(context);
        this.b = f74Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof hc9)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view instanceof tge) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f74 f74Var = this.b;
        n74 f0 = f74Var.f0();
        if (f0 == null) {
            return false;
        }
        if (motionEvent.getPointerCount() == 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.c = false;
                f0.n = false;
                f0.r = false;
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.f = false;
                return true;
            }
            if (!this.f && actionMasked == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (this.c || srh.a(x, y, this.d, this.e) > nm.e) {
                    this.c = true;
                    f0.n = true;
                    f0.e(x - this.d, y - this.e);
                    this.d = x;
                    this.e = y;
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                f0.n = false;
                f0.r = true;
                if (!this.c) {
                    f74Var.A();
                }
                invalidate();
                return false;
            }
            return true;
        }
        f0.n = false;
        f0.r = true;
        this.c = false;
        this.f = true;
        invalidate();
        return true;
    }
}
