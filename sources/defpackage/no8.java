package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class no8 extends l4b {
    public int a0;
    public boolean b0;
    public int c0;
    public final so8 d0;

    public no8(so8 so8Var, Context context) {
        super(context, null);
        this.d0 = so8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        yz3 yz3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean R1 = cm.R1();
        so8 so8Var = this.d0;
        if (R1) {
            so8Var.k0 = (byte) 4;
        } else {
            Point point = cm.q;
            if (point.x > point.y) {
                so8Var.k0 = (byte) 4;
            } else {
                so8Var.k0 = (byte) 3;
            }
        }
        this.b0 = true;
        int M = ((size2 - cm.M(4.0f)) - cm.M(4.0f)) / so8Var.k0;
        so8Var.V = M;
        if (this.c0 != M) {
            this.c0 = M;
            cm.f3(new p88(this, (byte) 24));
        }
        boolean z = so8Var.c0;
        oo8 oo8Var = so8Var.Q;
        if (z) {
            oo8Var.x1(1);
        } else {
            oo8Var.x1(Math.max(1, ((so8Var.k0 - 1) * cm.M(2.0f)) + (so8Var.V * so8Var.k0)));
        }
        this.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (cm.M(20.0f) >= 0 && !cm.E && so8Var.h0 != null && so8Var.d0.getParent() == this) {
            size4 -= so8Var.h0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (J > cm.M(20.0f) && (yz3Var = so8Var.h0) != null) {
            this.b0 = true;
            yz3Var.k();
            this.b0 = false;
        }
        yz3 yz3Var2 = so8Var.h0;
        if (yz3Var2 != null && yz3Var2.e) {
            so8Var.fragmentView.setTranslationY(0.0f);
            so8Var.O.setTranslationY(0.0f);
            so8Var.R.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                yz3 yz3Var3 = so8Var.h0;
                if (yz3Var3 != null && yz3Var3.n(childAt)) {
                    if (!cm.E && !cm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (cm.R1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (cm.R1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(f), getPaddingTop() + (i3 - cm.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - cm.m), 1073741824));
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
