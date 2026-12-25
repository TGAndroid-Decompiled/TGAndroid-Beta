package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class bp8 extends j5b {
    public int a0;
    public boolean b0;
    public int c0;
    public final gp8 d0;

    public bp8(gp8 gp8Var, Context context) {
        super(context, null);
        this.d0 = gp8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        e14 e14Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean S1 = cn.S1();
        gp8 gp8Var = this.d0;
        if (S1) {
            gp8Var.k0 = (byte) 4;
        } else {
            Point point = cn.q;
            if (point.x > point.y) {
                gp8Var.k0 = (byte) 4;
            } else {
                gp8Var.k0 = (byte) 3;
            }
        }
        this.b0 = true;
        int M = ((size2 - cn.M(4.0f)) - cn.M(4.0f)) / gp8Var.k0;
        gp8Var.V = M;
        if (this.c0 != M) {
            this.c0 = M;
            cn.g3(new uo8(this, (byte) 2));
        }
        boolean z = gp8Var.c0;
        cp8 cp8Var = gp8Var.Q;
        if (z) {
            cp8Var.x1(1);
        } else {
            cp8Var.x1(Math.max(1, ((gp8Var.k0 - 1) * cn.M(2.0f)) + (gp8Var.V * gp8Var.k0)));
        }
        this.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (cn.M(20.0f) >= 0 && !cn.E && gp8Var.h0 != null && gp8Var.d0.getParent() == this) {
            size4 -= gp8Var.h0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (J > cn.M(20.0f) && (e14Var = gp8Var.h0) != null) {
            this.b0 = true;
            e14Var.k();
            this.b0 = false;
        }
        e14 e14Var2 = gp8Var.h0;
        if (e14Var2 != null && e14Var2.e) {
            gp8Var.fragmentView.setTranslationY(0.0f);
            gp8Var.O.setTranslationY(0.0f);
            gp8Var.R.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                e14 e14Var3 = gp8Var.h0;
                if (e14Var3 != null && e14Var3.n(childAt)) {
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
