package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class h74 extends FrameLayout {
    public boolean a;
    public final g74 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public h74(Context context, g74 g74Var) {
        super(context);
        this.b = g74Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof zd9)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (view instanceof pje) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        g74 g74Var = this.b;
        o74 h0 = g74Var.h0();
        if (h0 == null) {
            return false;
        }
        if (motionEvent.getPointerCount() == 1) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.c = false;
                h0.n = false;
                h0.r = false;
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.f = false;
                return true;
            }
            if (!this.f && actionMasked == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (this.c || lvh.a(x, y, this.d, this.e) > nm.e) {
                    this.c = true;
                    h0.n = true;
                    h0.e(x - this.d, y - this.e);
                    this.d = x;
                    this.e = y;
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                h0.n = false;
                h0.r = true;
                if (!this.c) {
                    g74Var.A();
                }
                invalidate();
                return false;
            }
            return true;
        }
        h0.n = false;
        h0.r = true;
        this.c = false;
        this.f = true;
        invalidate();
        return true;
    }
}
