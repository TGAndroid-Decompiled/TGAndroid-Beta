package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class qg8 extends bva {
    public int T;
    public boolean U;
    public int V;
    public final vg8 W;

    public qg8(vg8 vg8Var, Context context) {
        super(context, null);
        this.W = vg8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        vw3 vw3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean R1 = am.R1();
        vg8 vg8Var = this.W;
        if (R1) {
            vg8Var.h0 = (byte) 4;
        } else {
            Point point = am.q;
            if (point.x > point.y) {
                vg8Var.h0 = (byte) 4;
            } else {
                vg8Var.h0 = (byte) 3;
            }
        }
        this.U = true;
        int M = ((size2 - am.M(4.0f)) - am.M(4.0f)) / vg8Var.h0;
        vg8Var.S = M;
        if (this.V != M) {
            this.V = M;
            am.f3(new w48(this, (byte) 20));
        }
        boolean z = vg8Var.Z;
        rg8 rg8Var = vg8Var.N;
        if (z) {
            rg8Var.x1(1);
        } else {
            rg8Var.x1(Math.max(1, ((vg8Var.h0 - 1) * am.M(2.0f)) + (vg8Var.S * vg8Var.h0)));
        }
        this.U = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (am.M(20.0f) >= 0 && !am.E && vg8Var.e0 != null && vg8Var.a0.getParent() == this) {
            size4 -= vg8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (J > am.M(20.0f) && (vw3Var = vg8Var.e0) != null) {
            this.U = true;
            vw3Var.k();
            this.U = false;
        }
        vw3 vw3Var2 = vg8Var.e0;
        if (vw3Var2 != null && vw3Var2.e) {
            vg8Var.fragmentView.setTranslationY(0.0f);
            vg8Var.L.setTranslationY(0.0f);
            vg8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                vw3 vw3Var3 = vg8Var.e0;
                if (vw3Var3 != null && vw3Var3.n(childAt)) {
                    if (!am.E && !am.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (am.R1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (am.R1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(am.M(f), getPaddingTop() + (i3 - am.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - am.m), 1073741824));
                    }
                } else {
                    measureChildWithMargins(childAt, i, 0, i4, 0);
                }
            }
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
