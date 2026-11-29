package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class nb8 extends rpa {
    public int m0;
    public boolean n0;
    public int o0;
    public final sb8 p0;

    public nb8(sb8 sb8Var, Context context) {
        super(context, null);
        this.p0 = sb8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        qv3 qv3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean O1 = hm.O1();
        sb8 sb8Var = this.p0;
        if (O1) {
            sb8Var.h0 = (byte) 4;
        } else {
            Point point = hm.q;
            if (point.x > point.y) {
                sb8Var.h0 = (byte) 4;
            } else {
                sb8Var.h0 = (byte) 3;
            }
        }
        this.n0 = true;
        int L = ((size2 - hm.L(4.0f)) - hm.L(4.0f)) / sb8Var.h0;
        sb8Var.S = L;
        if (this.o0 != L) {
            this.o0 = L;
            hm.c3(new z48(this, (byte) 11));
        }
        boolean z = sb8Var.Z;
        ob8 ob8Var = sb8Var.N;
        if (z) {
            ob8Var.x1(1);
        } else {
            ob8Var.x1(Math.max(1, ((sb8Var.h0 - 1) * hm.L(2.0f)) + (sb8Var.S * sb8Var.h0)));
        }
        this.n0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int Q = Q();
        if (hm.L(20.0f) >= 0 && !hm.E && sb8Var.e0 != null && sb8Var.a0.getParent() == this) {
            size4 -= sb8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (Q > hm.L(20.0f) && (qv3Var = sb8Var.e0) != null) {
            this.n0 = true;
            qv3Var.j();
            this.n0 = false;
        }
        qv3 qv3Var2 = sb8Var.e0;
        if (qv3Var2 != null && qv3Var2.e) {
            sb8Var.fragmentView.setTranslationY(0.0f);
            sb8Var.L.setTranslationY(0.0f);
            sb8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                qv3 qv3Var3 = sb8Var.e0;
                if (qv3Var3 != null && qv3Var3.l(childAt)) {
                    if (!hm.E && !hm.O1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (hm.O1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (hm.O1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(f), getPaddingTop() + (i3 - hm.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - hm.m), 1073741824));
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
