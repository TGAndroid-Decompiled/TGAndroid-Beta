package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class od8 extends vra {
    public int m0;
    public boolean n0;
    public int o0;
    public final td8 p0;

    public od8(td8 td8Var, Context context) {
        super(context, null);
        this.p0 = td8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        uv3 uv3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean P1 = gl.P1();
        td8 td8Var = this.p0;
        if (P1) {
            td8Var.h0 = (byte) 4;
        } else {
            Point point = gl.q;
            if (point.x > point.y) {
                td8Var.h0 = (byte) 4;
            } else {
                td8Var.h0 = (byte) 3;
            }
        }
        this.n0 = true;
        int M = ((size2 - gl.M(4.0f)) - gl.M(4.0f)) / td8Var.h0;
        td8Var.S = M;
        if (this.o0 != M) {
            this.o0 = M;
            gl.d3(new a78(this, (byte) 11));
        }
        boolean z = td8Var.Z;
        pd8 pd8Var = td8Var.N;
        if (z) {
            pd8Var.x1(1);
        } else {
            pd8Var.x1(Math.max(1, ((td8Var.h0 - 1) * gl.M(2.0f)) + (td8Var.S * td8Var.h0)));
        }
        this.n0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int Q = Q();
        if (gl.M(20.0f) >= 0 && !gl.E && td8Var.e0 != null && td8Var.a0.getParent() == this) {
            size4 -= td8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (Q > gl.M(20.0f) && (uv3Var = td8Var.e0) != null) {
            this.n0 = true;
            uv3Var.k();
            this.n0 = false;
        }
        uv3 uv3Var2 = td8Var.e0;
        if (uv3Var2 != null && uv3Var2.e) {
            td8Var.fragmentView.setTranslationY(0.0f);
            td8Var.L.setTranslationY(0.0f);
            td8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                uv3 uv3Var3 = td8Var.e0;
                if (uv3Var3 != null && uv3Var3.n(childAt)) {
                    if (!gl.E && !gl.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (gl.P1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (gl.P1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(f), getPaddingTop() + (i3 - gl.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - gl.m), 1073741824));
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
