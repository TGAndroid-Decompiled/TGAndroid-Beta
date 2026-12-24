package defpackage;

import android.content.Context;
import android.view.View;
public final class ci8 extends oya {
    public int U;
    public boolean V;
    public final ei8 W;

    public ci8(ei8 ei8Var, Context context) {
        super(context, null);
        this.W = ei8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ci8 ci8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = bm.M(20.0f);
        int i4 = 0;
        ei8 ei8Var = this.W;
        if (M >= 0) {
            if (!bm.E) {
                size2 -= ei8Var.P.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.V = true;
            ei8Var.P.k();
            this.V = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                nx3 nx3Var = ei8Var.P;
                if (nx3Var != null && nx3Var.n(childAt)) {
                    if (!bm.E && !bm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (bm.S1()) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        if (bm.S1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(f), this.getPaddingTop() + (size2 - bm.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - bm.m), 1073741824));
                    }
                } else {
                    ci8Var = this;
                    i3 = i;
                    ci8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = ci8Var;
                    i = i3;
                }
            }
            ci8Var = this;
            i3 = i;
            i4++;
            this = ci8Var;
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
