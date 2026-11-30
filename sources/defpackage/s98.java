package defpackage;

import android.content.Context;
import android.view.View;
public final class s98 extends jpa {
    public int g0;
    public boolean h0;
    public final u98 i0;

    public s98(u98 u98Var, Context context) {
        super(context, null);
        this.i0 = u98Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s98.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        s98 s98Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = gl.M(20.0f);
        int i4 = 0;
        u98 u98Var = this.i0;
        if (M >= 0) {
            if (!gl.E) {
                size2 -= u98Var.N.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.h0 = true;
            u98Var.N.j();
            this.h0 = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                su3 su3Var = u98Var.N;
                if (su3Var != null && su3Var.l(childAt)) {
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
                    s98Var = this;
                    i3 = i;
                    s98Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = s98Var;
                    i = i3;
                }
            }
            s98Var = this;
            i3 = i;
            i4++;
            this = s98Var;
            i = i3;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.h0) {
            return;
        }
        super.requestLayout();
    }
}
