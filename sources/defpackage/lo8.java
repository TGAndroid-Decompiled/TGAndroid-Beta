package defpackage;

import android.content.Context;
import android.view.View;
public final class lo8 extends b6b {
    public int a0;
    public boolean b0;
    public final no8 c0;

    public lo8(no8 no8Var, Context context) {
        super(context, null);
        this.c0 = no8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lo8 lo8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = an.M(20.0f);
        int i4 = 0;
        no8 no8Var = this.c0;
        if (M >= 0) {
            if (!an.E) {
                size2 -= no8Var.S.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.b0 = true;
            no8Var.S.k();
            this.b0 = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                b14 b14Var = no8Var.S;
                if (b14Var != null && b14Var.n(childAt)) {
                    if (!an.E && !an.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (an.S1()) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        if (an.S1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(an.M(f), this.getPaddingTop() + (size2 - an.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - an.m), 1073741824));
                    }
                } else {
                    lo8Var = this;
                    i3 = i;
                    lo8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = lo8Var;
                    i = i3;
                }
            }
            lo8Var = this;
            i3 = i;
            i4++;
            this = lo8Var;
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
