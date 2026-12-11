package defpackage;

import android.content.Context;
import android.view.View;
public final class ff8 extends bva {
    public int T;
    public boolean U;
    public final hf8 V;

    public ff8(hf8 hf8Var, Context context) {
        super(context, null);
        this.V = hf8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ff8 ff8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = am.M(20.0f);
        int i4 = 0;
        hf8 hf8Var = this.V;
        if (M >= 0) {
            if (!am.E) {
                size2 -= hf8Var.P.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.U = true;
            hf8Var.P.k();
            this.U = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                vw3 vw3Var = hf8Var.P;
                if (vw3Var != null && vw3Var.n(childAt)) {
                    if (!am.E && !am.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (am.R1()) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        if (am.R1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(am.M(f), this.getPaddingTop() + (size2 - am.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - am.m), 1073741824));
                    }
                } else {
                    ff8Var = this;
                    i3 = i;
                    ff8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = ff8Var;
                    i = i3;
                }
            }
            ff8Var = this;
            i3 = i;
            i4++;
            this = ff8Var;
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
