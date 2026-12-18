package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
public final class im2 extends NestedScrollView {
    public boolean c0;
    public final mm2 d0;

    public im2(mm2 mm2Var, Activity activity) {
        super(activity);
        this.d0 = mm2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        mm2 mm2Var = this.d0;
        int scrollY = (int) ((getScrollY() + (mm2Var.p1 - mm2Var.u0)) - getTranslationY());
        Drawable drawable = mm2Var.k1;
        drawable.setBounds(0, scrollY, getMeasuredWidth(), cm.M(19.0f) + mm2Var.m1.getMeasuredHeight() + scrollY + mm2Var.u0);
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            mm2 mm2Var = this.d0;
            if (mm2Var.p1 != 0 && motionEvent.getY() < mm2Var.p1) {
                mm2Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.x0();
    }

    @Override
    public final void onMeasure(int r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im2.onMeasure(int, int):void");
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.d0.x0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d0.L && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.c0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d0.x0();
    }
}
