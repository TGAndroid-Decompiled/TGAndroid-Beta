package defpackage;

import android.content.Context;
import android.view.View;
public final class po8 extends i6b {
    public int a0;
    public boolean b0;
    public final ro8 c0;

    public po8(ro8 ro8Var, Context context) {
        super(context, null);
        this.c0 = ro8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        po8 po8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = cn.M(20.0f);
        int i4 = 0;
        ro8 ro8Var = this.c0;
        if (M >= 0) {
            if (!cn.E) {
                size2 -= ro8Var.S.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.b0 = true;
            ro8Var.S.k();
            this.b0 = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                g14 g14Var = ro8Var.S;
                if (g14Var != null && g14Var.n(childAt)) {
                    if (!cn.E && !cn.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (cn.S1()) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        if (cn.S1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(f), this.getPaddingTop() + (size2 - cn.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - cn.m), 1073741824));
                    }
                } else {
                    po8Var = this;
                    i3 = i;
                    po8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = po8Var;
                    i = i3;
                }
            }
            po8Var = this;
            i3 = i;
            i4++;
            this = po8Var;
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
