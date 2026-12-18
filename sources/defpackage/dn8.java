package defpackage;

import android.content.Context;
import android.view.View;
public final class dn8 extends l4b {
    public int a0;
    public boolean b0;
    public final fn8 c0;

    public dn8(fn8 fn8Var, Context context) {
        super(context, null);
        this.c0 = fn8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dn8 dn8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = cm.M(20.0f);
        int i4 = 0;
        fn8 fn8Var = this.c0;
        if (M >= 0) {
            if (!cm.E) {
                size2 -= fn8Var.S.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.b0 = true;
            fn8Var.S.k();
            this.b0 = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                yz3 yz3Var = fn8Var.S;
                if (yz3Var != null && yz3Var.n(childAt)) {
                    if (!cm.E && !cm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (cm.R1()) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        if (cm.R1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(f), this.getPaddingTop() + (size2 - cm.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - cm.m), 1073741824));
                    }
                } else {
                    dn8Var = this;
                    i3 = i;
                    dn8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = dn8Var;
                    i = i3;
                }
            }
            dn8Var = this;
            i3 = i;
            i4++;
            this = dn8Var;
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
