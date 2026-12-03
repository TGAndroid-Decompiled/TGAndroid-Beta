package defpackage;

import android.content.Context;
import android.view.View;
public final class tc8 extends osa {
    public int q0;
    public boolean r0;
    public final vc8 s0;

    public tc8(vc8 vc8Var, Context context) {
        super(context, null);
        this.s0 = vc8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tc8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tc8 tc8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = ol.M(20.0f);
        int i4 = 0;
        vc8 vc8Var = this.s0;
        if (M >= 0) {
            if (!ol.E) {
                size2 -= vc8Var.P.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.r0 = true;
            vc8Var.P.k();
            this.r0 = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                nw3 nw3Var = vc8Var.P;
                if (nw3Var != null && nw3Var.n(childAt)) {
                    if (!ol.E && !ol.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (ol.P1()) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        if (ol.P1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(f), this.getPaddingTop() + (size2 - ol.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - ol.m), 1073741824));
                    }
                } else {
                    tc8Var = this;
                    i3 = i;
                    tc8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = tc8Var;
                    i = i3;
                }
            }
            tc8Var = this;
            i3 = i;
            i4++;
            this = tc8Var;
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
