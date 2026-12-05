package defpackage;

import android.content.Context;
import android.view.View;
public final class ce8 extends bua {
    public int q0;
    public boolean r0;
    public final ee8 s0;

    public ce8(ee8 ee8Var, Context context) {
        super(context, null);
        this.s0 = ee8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ce8 ce8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = pl.M(20.0f);
        int i4 = 0;
        ee8 ee8Var = this.s0;
        if (M >= 0) {
            if (!pl.E) {
                size2 -= ee8Var.P.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.r0 = true;
            ee8Var.P.k();
            this.r0 = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                pw3 pw3Var = ee8Var.P;
                if (pw3Var != null && pw3Var.n(childAt)) {
                    if (!pl.E && !pl.Q1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (pl.Q1()) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        if (pl.Q1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(f), this.getPaddingTop() + (size2 - pl.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - pl.m), 1073741824));
                    }
                } else {
                    ce8Var = this;
                    i3 = i;
                    ce8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = ce8Var;
                    i = i3;
                }
            }
            ce8Var = this;
            i3 = i;
            i4++;
            this = ce8Var;
            i = i3;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.r0) {
            return;
        }
        super.requestLayout();
    }
}
