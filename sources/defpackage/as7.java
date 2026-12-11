package defpackage;

import android.view.MotionEvent;
import android.view.View;
public final class as7 extends rj4 {
    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        nj4 nj4Var;
        int paddingRight = getPaddingRight() + getPaddingLeft() + (am.M(11.5f) << 1);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < getTabsCount(); i5++) {
            if (i5 >= 0 && i5 < getTabsCount()) {
                nj4Var = (nj4) this.h.get(i5);
            } else {
                nj4Var = null;
            }
            i4 = gp9.w(24.0f, nj4Var.a(false), i4);
        }
        if (getTabsCount() > 0) {
            i3 = Math.round((i4 * 0.25f) / getTabsCount());
        }
        setExtraTabWidth(i3);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((getTabsCount() * i3) + i4 + paddingRight, 1073741824), i2);
    }
}
