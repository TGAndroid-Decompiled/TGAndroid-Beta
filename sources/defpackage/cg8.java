package defpackage;

import android.content.Context;
import android.view.View;
public final class cg8 extends zua {
    public int a0;
    public boolean b0;
    public final eg8 c0;

    public cg8(eg8 eg8Var, Context context) {
        super(context, null);
        this.c0 = eg8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cg8 cg8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = nm.M(20.0f);
        int i4 = 0;
        eg8 eg8Var = this.c0;
        if (M >= 0) {
            if (!nm.E) {
                size2 -= eg8Var.S.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.b0 = true;
            eg8Var.S.k();
            this.b0 = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                zx3 zx3Var = eg8Var.S;
                if (zx3Var != null && zx3Var.n(childAt)) {
                    if (!nm.E && !nm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (nm.S1()) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        if (nm.S1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(f), this.getPaddingTop() + (size2 - nm.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - nm.m), 1073741824));
                    }
                } else {
                    cg8Var = this;
                    i3 = i;
                    cg8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = cg8Var;
                    i = i3;
                }
            }
            cg8Var = this;
            i3 = i;
            i4++;
            this = cg8Var;
            i = i3;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.b0) {
            return;
        }
        super.requestLayout();
    }
}
