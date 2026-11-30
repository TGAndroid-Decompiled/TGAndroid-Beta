package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class lc8 extends rqa {
    public int m0;
    public boolean n0;
    public int o0;
    public final qc8 p0;

    public lc8(qc8 qc8Var, Context context) {
        super(context, null);
        this.p0 = qc8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        vu3 vu3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean P1 = hl.P1();
        qc8 qc8Var = this.p0;
        if (P1) {
            qc8Var.h0 = (byte) 4;
        } else {
            Point point = hl.q;
            if (point.x > point.y) {
                qc8Var.h0 = (byte) 4;
            } else {
                qc8Var.h0 = (byte) 3;
            }
        }
        this.n0 = true;
        int M = ((size2 - hl.M(4.0f)) - hl.M(4.0f)) / qc8Var.h0;
        qc8Var.S = M;
        if (this.o0 != M) {
            this.o0 = M;
            hl.d3(new a68(this, (byte) 10));
        }
        boolean z = qc8Var.Z;
        mc8 mc8Var = qc8Var.N;
        if (z) {
            mc8Var.x1(1);
        } else {
            mc8Var.x1(Math.max(1, ((qc8Var.h0 - 1) * hl.M(2.0f)) + (qc8Var.S * qc8Var.h0)));
        }
        this.n0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int Q = Q();
        if (hl.M(20.0f) >= 0 && !hl.E && qc8Var.e0 != null && qc8Var.a0.getParent() == this) {
            size4 -= qc8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (Q > hl.M(20.0f) && (vu3Var = qc8Var.e0) != null) {
            this.n0 = true;
            vu3Var.j();
            this.n0 = false;
        }
        vu3 vu3Var2 = qc8Var.e0;
        if (vu3Var2 != null && vu3Var2.e) {
            qc8Var.fragmentView.setTranslationY(0.0f);
            qc8Var.L.setTranslationY(0.0f);
            qc8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                vu3 vu3Var3 = qc8Var.e0;
                if (vu3Var3 != null && vu3Var3.l(childAt)) {
                    if (!hl.E && !hl.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (hl.P1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (hl.P1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(hl.M(f), getPaddingTop() + (i3 - hl.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - hl.m), 1073741824));
                    }
                } else {
                    measureChildWithMargins(childAt, i, 0, i4, 0);
                }
            }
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
