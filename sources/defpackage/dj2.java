package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
public final class dj2 extends NestedScrollView {
    public boolean W;
    public final hj2 a0;

    public dj2(hj2 hj2Var, Activity activity) {
        super(activity);
        this.a0 = hj2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hj2 hj2Var = this.a0;
        int scrollY = (int) ((getScrollY() + (hj2Var.q1 - hj2Var.t0)) - getTranslationY());
        Drawable drawable = hj2Var.l1;
        drawable.setBounds(0, scrollY, getMeasuredWidth(), gl.M(19.0f) + hj2Var.n1.getMeasuredHeight() + scrollY + hj2Var.t0);
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            hj2 hj2Var = this.a0;
            if (hj2Var.q1 != 0 && motionEvent.getY() < hj2Var.q1) {
                hj2Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a0.E0();
    }

    @Override
    public final void onMeasure(int r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj2.onMeasure(int, int):void");
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.a0.E0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a0.J && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.W) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.a0.E0();
    }
}
