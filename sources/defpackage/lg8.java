package defpackage;

import android.content.Context;
import android.view.View;
public final class lg8 extends nwa {
    public int U;
    public boolean V;
    public final ng8 W;

    public lg8(ng8 ng8Var, Context context) {
        super(context, null);
        this.W = ng8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lg8 lg8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = bm.M(20.0f);
        int i4 = 0;
        ng8 ng8Var = this.W;
        if (M >= 0) {
            if (!bm.E) {
                size2 -= ng8Var.P.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.V = true;
            ng8Var.P.k();
            this.V = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                mx3 mx3Var = ng8Var.P;
                if (mx3Var != null && mx3Var.n(childAt)) {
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
                    lg8Var = this;
                    i3 = i;
                    lg8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = lg8Var;
                    i = i3;
                }
            }
            lg8Var = this;
            i3 = i;
            i4++;
            this = lg8Var;
            i = i3;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.V) {
            return;
        }
        super.requestLayout();
    }
}
