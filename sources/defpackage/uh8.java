package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class uh8 extends mwa {
    public int U;
    public boolean V;
    public int W;
    public final zh8 a0;

    public uh8(zh8 zh8Var, Context context) {
        super(context, null);
        this.a0 = zh8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        lx3 lx3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean R1 = bm.R1();
        zh8 zh8Var = this.a0;
        if (R1) {
            zh8Var.h0 = (byte) 4;
        } else {
            Point point = bm.q;
            if (point.x > point.y) {
                zh8Var.h0 = (byte) 4;
            } else {
                zh8Var.h0 = (byte) 3;
            }
        }
        this.V = true;
        int M = ((size2 - bm.M(4.0f)) - bm.M(4.0f)) / zh8Var.h0;
        zh8Var.S = M;
        if (this.W != M) {
            this.W = M;
            bm.f3(new i38(this, (byte) 22));
        }
        boolean z = zh8Var.Z;
        vh8 vh8Var = zh8Var.N;
        if (z) {
            vh8Var.x1(1);
        } else {
            vh8Var.x1(Math.max(1, ((zh8Var.h0 - 1) * bm.M(2.0f)) + (zh8Var.S * zh8Var.h0)));
        }
        this.V = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (bm.M(20.0f) >= 0 && !bm.E && zh8Var.e0 != null && zh8Var.a0.getParent() == this) {
            size4 -= zh8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (J > bm.M(20.0f) && (lx3Var = zh8Var.e0) != null) {
            this.V = true;
            lx3Var.k();
            this.V = false;
        }
        lx3 lx3Var2 = zh8Var.e0;
        if (lx3Var2 != null && lx3Var2.e) {
            zh8Var.fragmentView.setTranslationY(0.0f);
            zh8Var.L.setTranslationY(0.0f);
            zh8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                lx3 lx3Var3 = zh8Var.e0;
                if (lx3Var3 != null && lx3Var3.n(childAt)) {
                    if (!bm.E && !bm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (bm.R1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (bm.R1()) {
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
