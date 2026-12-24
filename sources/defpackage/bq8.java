package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class bq8 extends i6b {
    public int a0;
    public boolean b0;
    public int c0;
    public final gq8 d0;

    public bq8(gq8 gq8Var, Context context) {
        super(context, null);
        this.d0 = gq8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        g14 g14Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean S1 = cn.S1();
        gq8 gq8Var = this.d0;
        if (S1) {
            gq8Var.k0 = (byte) 4;
        } else {
            Point point = cn.q;
            if (point.x > point.y) {
                gq8Var.k0 = (byte) 4;
            } else {
                gq8Var.k0 = (byte) 3;
            }
        }
        this.b0 = true;
        int M = ((size2 - cn.M(4.0f)) - cn.M(4.0f)) / gq8Var.k0;
        gq8Var.V = M;
        if (this.c0 != M) {
            this.c0 = M;
            cn.g3(new aq8(this, (byte) 0));
        }
        boolean z = gq8Var.c0;
        cq8 cq8Var = gq8Var.Q;
        if (z) {
            cq8Var.x1(1);
        } else {
            cq8Var.x1(Math.max(1, ((gq8Var.k0 - 1) * cn.M(2.0f)) + (gq8Var.V * gq8Var.k0)));
        }
        this.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (cn.M(20.0f) >= 0 && !cn.E && gq8Var.h0 != null && gq8Var.d0.getParent() == this) {
            size4 -= gq8Var.h0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        if (J > cn.M(20.0f) && (g14Var = gq8Var.h0) != null) {
            this.b0 = true;
            g14Var.k();
            this.b0 = false;
        }
        g14 g14Var2 = gq8Var.h0;
        if (g14Var2 != null && g14Var2.e) {
            gq8Var.fragmentView.setTranslationY(0.0f);
            gq8Var.O.setTranslationY(0.0f);
            gq8Var.R.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        int i4 = 0;
        while (i4 < childCount) {
            int i5 = makeMeasureSpec;
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                g14 g14Var3 = gq8Var.h0;
                if (g14Var3 != null && g14Var3.n(childAt)) {
                    if (!cn.E && !cn.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (cn.S1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (cn.S1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(f), getPaddingTop() + (i3 - cn.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - cn.m), 1073741824));
                    }
                } else {
                    measureChildWithMargins(childAt, i, 0, i5, 0);
                }
            }
            i4++;
            makeMeasureSpec = i5;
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
