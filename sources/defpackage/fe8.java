package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class fe8 extends psa {
    public int q0;
    public boolean r0;
    public int s0;
    public final ke8 t0;

    public fe8(ke8 ke8Var, Context context) {
        super(context, null);
        this.t0 = ke8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        nw3 nw3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean P1 = ol.P1();
        ke8 ke8Var = this.t0;
        if (P1) {
            ke8Var.h0 = (byte) 4;
        } else {
            Point point = ol.q;
            if (point.x > point.y) {
                ke8Var.h0 = (byte) 4;
            } else {
                ke8Var.h0 = (byte) 3;
            }
        }
        this.r0 = true;
        int M = ((size2 - ol.M(4.0f)) - ol.M(4.0f)) / ke8Var.h0;
        ke8Var.S = M;
        if (this.s0 != M) {
            this.s0 = M;
            ol.d3(new v58(this, (byte) 13));
        }
        boolean z = ke8Var.Z;
        ge8 ge8Var = ke8Var.N;
        if (z) {
            ge8Var.x1(1);
        } else {
            ge8Var.x1(Math.max(1, ((ke8Var.h0 - 1) * ol.M(2.0f)) + (ke8Var.S * ke8Var.h0)));
        }
        this.r0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int R = R();
        if (ol.M(20.0f) >= 0 && !ol.E && ke8Var.e0 != null && ke8Var.a0.getParent() == this) {
            size4 -= ke8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (R > ol.M(20.0f) && (nw3Var = ke8Var.e0) != null) {
            this.r0 = true;
            nw3Var.k();
            this.r0 = false;
        }
        nw3 nw3Var2 = ke8Var.e0;
        if (nw3Var2 != null && nw3Var2.e) {
            ke8Var.fragmentView.setTranslationY(0.0f);
            ke8Var.L.setTranslationY(0.0f);
            ke8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                nw3 nw3Var3 = ke8Var.e0;
                if (nw3Var3 != null && nw3Var3.n(childAt)) {
                    if (!ol.E && !ol.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (ol.P1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (ol.P1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(f), getPaddingTop() + (i3 - ol.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - ol.m), 1073741824));
                    }
                } else {
                    measureChildWithMargins(childAt, i, 0, i4, 0);
                }
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.r0) {
            return;
        }
        super.requestLayout();
    }
}
