package defpackage;

import android.content.Context;
import android.view.View;
public final class uh8 extends uwa {
    public int a0;
    public boolean b0;
    public final wh8 c0;

    public uh8(wh8 wh8Var, Context context) {
        super(context, null);
        this.c0 = wh8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        uh8 uh8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = nm.M(20.0f);
        int i4 = 0;
        wh8 wh8Var = this.c0;
        if (M >= 0) {
            if (!nm.E) {
                size2 -= wh8Var.S.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.b0 = true;
            wh8Var.S.k();
            this.b0 = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                ay3 ay3Var = wh8Var.S;
                if (ay3Var != null && ay3Var.n(childAt)) {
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
                    uh8Var = this;
                    i3 = i;
                    uh8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = uh8Var;
                    i = i3;
                }
            }
            uh8Var = this;
            i3 = i;
            i4++;
            this = uh8Var;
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
