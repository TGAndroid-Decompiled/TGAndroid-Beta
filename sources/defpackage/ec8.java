package defpackage;

import android.content.Context;
import android.view.View;
public final class ec8 extends wra {
    public int m0;
    public boolean n0;
    public final gc8 o0;

    public ec8(gc8 gc8Var, Context context) {
        super(context, null);
        this.o0 = gc8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ec8 ec8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = gl.M(20.0f);
        int i4 = 0;
        gc8 gc8Var = this.o0;
        if (M >= 0) {
            if (!gl.E) {
                size2 -= gc8Var.P.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.n0 = true;
            gc8Var.P.k();
            this.n0 = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                tv3 tv3Var = gc8Var.P;
                if (tv3Var != null && tv3Var.n(childAt)) {
                    if (!gl.E && !gl.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (gl.P1()) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        if (gl.P1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(f), this.getPaddingTop() + (size2 - gl.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - gl.m), 1073741824));
                    }
                } else {
                    ec8Var = this;
                    i3 = i;
                    ec8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = ec8Var;
                    i = i3;
                }
            }
            ec8Var = this;
            i3 = i;
            i4++;
            this = ec8Var;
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
