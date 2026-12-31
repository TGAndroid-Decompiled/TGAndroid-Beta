package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class le8 extends cqa {
    public int a0;
    public boolean b0;
    public int c0;
    public final pe8 d0;

    public le8(pe8 pe8Var, Context context) {
        super(context, null);
        this.d0 = pe8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        jw3 jw3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean S1 = pm.S1();
        pe8 pe8Var = this.d0;
        if (S1) {
            pe8Var.k0 = (byte) 4;
        } else {
            Point point = pm.q;
            if (point.x > point.y) {
                pe8Var.k0 = (byte) 4;
            } else {
                pe8Var.k0 = (byte) 3;
            }
        }
        this.b0 = true;
        int M = ((size2 - pm.M(4.0f)) - pm.M(4.0f)) / pe8Var.k0;
        pe8Var.V = M;
        if (this.c0 != M) {
            this.c0 = M;
            pm.h3(new ke8(this, (byte) 1));
        }
        boolean z = pe8Var.c0;
        me8 me8Var = pe8Var.Q;
        if (z) {
            me8Var.x1(1);
        } else {
            me8Var.x1(Math.max(1, ((pe8Var.k0 - 1) * pm.M(2.0f)) + (pe8Var.V * pe8Var.k0)));
        }
        this.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (pm.M(20.0f) >= 0 && !pm.E && pe8Var.h0 != null && pe8Var.d0.getParent() == this) {
            size4 -= pe8Var.h0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (J > pm.M(20.0f) && (jw3Var = pe8Var.h0) != null) {
            this.b0 = true;
            jw3Var.k();
            this.b0 = false;
        }
        jw3 jw3Var2 = pe8Var.h0;
        if (jw3Var2 != null && jw3Var2.e) {
            pe8Var.fragmentView.setTranslationY(0.0f);
            pe8Var.O.setTranslationY(0.0f);
            pe8Var.R.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                jw3 jw3Var3 = pe8Var.h0;
                if (jw3Var3 != null && jw3Var3.n(childAt)) {
                    if (!pm.E && !pm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (pm.S1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (pm.S1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(f), getPaddingTop() + (i3 - pm.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - pm.m), 1073741824));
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
