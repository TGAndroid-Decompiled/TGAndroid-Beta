package defpackage;

import android.content.Context;
import android.view.View;
public final class da8 extends rpa {
    public int m0;
    public boolean n0;
    public final fa8 o0;

    public da8(fa8 fa8Var, Context context) {
        super(context, null);
        this.o0 = fa8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        da8 da8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int L = hm.L(20.0f);
        int i4 = 0;
        fa8 fa8Var = this.o0;
        if (L >= 0) {
            if (!hm.E) {
                size2 -= fa8Var.P.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.n0 = true;
            fa8Var.P.j();
            this.n0 = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                qv3 qv3Var = fa8Var.P;
                if (qv3Var != null && qv3Var.l(childAt)) {
                    if (!hm.E && !hm.O1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (hm.O1()) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        if (hm.O1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(f), this.getPaddingTop() + (size2 - hm.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - hm.m), 1073741824));
                    }
                } else {
                    da8Var = this;
                    i3 = i;
                    da8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = da8Var;
                    i = i3;
                }
            }
            da8Var = this;
            i3 = i;
            i4++;
            this = da8Var;
            i = i3;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.n0) {
            return;
        }
        super.requestLayout();
    }
}
