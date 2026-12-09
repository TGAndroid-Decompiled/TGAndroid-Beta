package defpackage;

import android.content.Context;
import android.view.View;
public final class of8 extends hva {
    public int T;
    public boolean U;
    public final qf8 V;

    public of8(qf8 qf8Var, Context context) {
        super(context, null);
        this.V = qf8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        of8 of8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = bm.M(20.0f);
        int i4 = 0;
        qf8 qf8Var = this.V;
        if (M >= 0) {
            if (!bm.E) {
                size2 -= qf8Var.P.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.U = true;
            qf8Var.P.k();
            this.U = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                xw3 xw3Var = qf8Var.P;
                if (xw3Var != null && xw3Var.n(childAt)) {
                    if (!bm.E && !bm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (bm.R1()) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        if (bm.R1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(f), this.getPaddingTop() + (size2 - bm.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - bm.m), 1073741824));
                    }
                } else {
                    of8Var = this;
                    i3 = i;
                    of8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = of8Var;
                    i = i3;
                }
            }
            of8Var = this;
            i3 = i;
            i4++;
            this = of8Var;
            i = i3;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }
}
