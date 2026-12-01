package defpackage;

import android.view.MotionEvent;
import android.view.View;
public final class up7 extends gi4 {
    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ci4 ci4Var;
        int paddingRight = getPaddingRight() + getPaddingLeft() + (gl.M(11.5f) << 1);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < getTabsCount(); i5++) {
            if (i5 >= 0 && i5 < getTabsCount()) {
                ci4Var = (ci4) this.h.get(i5);
            } else {
                ci4Var = null;
            }
            i4 = mm9.v(24.0f, ci4Var.a(false), i4);
        }
        if (getTabsCount() > 0) {
            i3 = Math.round((i4 * 0.25f) / getTabsCount());
        }
        setExtraTabWidth(i3);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((getTabsCount() * i3) + i4 + paddingRight, 1073741824), i2);
    }
}
