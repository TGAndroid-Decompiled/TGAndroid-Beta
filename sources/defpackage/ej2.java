package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
public final class ej2 extends NestedScrollView {
    public boolean W;
    public final ij2 a0;

    public ej2(ij2 ij2Var, Activity activity) {
        super(activity);
        this.a0 = ij2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ij2 ij2Var = this.a0;
        int scrollY = (int) ((getScrollY() + (ij2Var.q1 - ij2Var.t0)) - getTranslationY());
        Drawable drawable = ij2Var.l1;
        drawable.setBounds(0, scrollY, getMeasuredWidth(), hl.M(19.0f) + ij2Var.n1.getMeasuredHeight() + scrollY + ij2Var.t0);
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ij2 ij2Var = this.a0;
            if (ij2Var.q1 != 0 && motionEvent.getY() < ij2Var.q1) {
                ij2Var.dismiss();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej2.onMeasure(int, int):void");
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
