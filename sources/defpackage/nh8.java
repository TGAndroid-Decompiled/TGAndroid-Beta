package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class nh8 extends zua {
    public int a0;
    public boolean b0;
    public int c0;
    public final sh8 d0;

    public nh8(sh8 sh8Var, Context context) {
        super(context, null);
        this.d0 = sh8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        zx3 zx3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean S1 = nm.S1();
        sh8 sh8Var = this.d0;
        if (S1) {
            sh8Var.k0 = (byte) 4;
        } else {
            Point point = nm.q;
            if (point.x > point.y) {
                sh8Var.k0 = (byte) 4;
            } else {
                sh8Var.k0 = (byte) 3;
            }
        }
        this.b0 = true;
        int M = ((size2 - nm.M(4.0f)) - nm.M(4.0f)) / sh8Var.k0;
        sh8Var.V = M;
        if (this.c0 != M) {
            this.c0 = M;
            nm.h3(new hh8(this, (byte) 2));
        }
        boolean z = sh8Var.c0;
        oh8 oh8Var = sh8Var.Q;
        if (z) {
            oh8Var.x1(1);
        } else {
            oh8Var.x1(Math.max(1, ((sh8Var.k0 - 1) * nm.M(2.0f)) + (sh8Var.V * sh8Var.k0)));
        }
        this.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (nm.M(20.0f) >= 0 && !nm.E && sh8Var.h0 != null && sh8Var.d0.getParent() == this) {
            size4 -= sh8Var.h0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (J > nm.M(20.0f) && (zx3Var = sh8Var.h0) != null) {
            this.b0 = true;
            zx3Var.k();
            this.b0 = false;
        }
        zx3 zx3Var2 = sh8Var.h0;
        if (zx3Var2 != null && zx3Var2.e) {
            sh8Var.fragmentView.setTranslationY(0.0f);
            sh8Var.O.setTranslationY(0.0f);
            sh8Var.R.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                zx3 zx3Var3 = sh8Var.h0;
                if (zx3Var3 != null && zx3Var3.n(childAt)) {
                    if (!nm.E && !nm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (nm.S1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (nm.S1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(f), getPaddingTop() + (i3 - nm.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - nm.m), 1073741824));
                    }
                } else {
                    measureChildWithMargins(childAt, i, 0, i4, 0);
                }
            }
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
