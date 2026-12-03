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
        ow3 ow3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean Q1 = pl.Q1();
        ke8 ke8Var = this.t0;
        if (Q1) {
            ke8Var.h0 = (byte) 4;
        } else {
            Point point = pl.q;
            if (point.x > point.y) {
                ke8Var.h0 = (byte) 4;
            } else {
                ke8Var.h0 = (byte) 3;
            }
        }
        this.r0 = true;
        int M = ((size2 - pl.M(4.0f)) - pl.M(4.0f)) / ke8Var.h0;
        ke8Var.S = M;
        if (this.s0 != M) {
            this.s0 = M;
            pl.e3(new v58(this, (byte) 13));
        }
        boolean z = ke8Var.Z;
        ge8 ge8Var = ke8Var.N;
        if (z) {
            ge8Var.x1(1);
        } else {
            ge8Var.x1(Math.max(1, ((ke8Var.h0 - 1) * pl.M(2.0f)) + (ke8Var.S * ke8Var.h0)));
        }
        this.r0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int R = R();
        if (pl.M(20.0f) >= 0 && !pl.E && ke8Var.e0 != null && ke8Var.a0.getParent() == this) {
            size4 -= ke8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (R > pl.M(20.0f) && (ow3Var = ke8Var.e0) != null) {
            this.r0 = true;
            ow3Var.k();
            this.r0 = false;
        }
        ow3 ow3Var2 = ke8Var.e0;
        if (ow3Var2 != null && ow3Var2.e) {
            ke8Var.fragmentView.setTranslationY(0.0f);
            ke8Var.L.setTranslationY(0.0f);
            ke8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                ow3 ow3Var3 = ke8Var.e0;
                if (ow3Var3 != null && ow3Var3.n(childAt)) {
                    if (!pl.E && !pl.Q1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (pl.Q1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (pl.Q1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(f), getPaddingTop() + (i3 - pl.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - pl.m), 1073741824));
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
