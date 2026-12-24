package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class mj8 extends oya {
    public int U;
    public boolean V;
    public int W;
    public final rj8 a0;

    public mj8(rj8 rj8Var, Context context) {
        super(context, null);
        this.a0 = rj8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        nx3 nx3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean S1 = bm.S1();
        rj8 rj8Var = this.a0;
        if (S1) {
            rj8Var.h0 = (byte) 4;
        } else {
            Point point = bm.q;
            if (point.x > point.y) {
                rj8Var.h0 = (byte) 4;
            } else {
                rj8Var.h0 = (byte) 3;
            }
        }
        this.V = true;
        int M = ((size2 - bm.M(4.0f)) - bm.M(4.0f)) / rj8Var.h0;
        rj8Var.S = M;
        if (this.W != M) {
            this.W = M;
            bm.g3(new a58(this, (byte) 22));
        }
        boolean z = rj8Var.Z;
        nj8 nj8Var = rj8Var.N;
        if (z) {
            nj8Var.x1(1);
        } else {
            nj8Var.x1(Math.max(1, ((rj8Var.h0 - 1) * bm.M(2.0f)) + (rj8Var.S * rj8Var.h0)));
        }
        this.V = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (bm.M(20.0f) >= 0 && !bm.E && rj8Var.e0 != null && rj8Var.a0.getParent() == this) {
            size4 -= rj8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (J > bm.M(20.0f) && (nx3Var = rj8Var.e0) != null) {
            this.V = true;
            nx3Var.k();
            this.V = false;
        }
        nx3 nx3Var2 = rj8Var.e0;
        if (nx3Var2 != null && nx3Var2.e) {
            rj8Var.fragmentView.setTranslationY(0.0f);
            rj8Var.L.setTranslationY(0.0f);
            rj8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                nx3 nx3Var3 = rj8Var.e0;
                if (nx3Var3 != null && nx3Var3.n(childAt)) {
                    if (!bm.E && !bm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (bm.S1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (bm.S1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(f), getPaddingTop() + (i3 - bm.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - bm.m), 1073741824));
                    }
                } else {
                    measureChildWithMargins(childAt, i, 0, i4, 0);
                }
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.V) {
            return;
        }
        super.requestLayout();
    }
}
