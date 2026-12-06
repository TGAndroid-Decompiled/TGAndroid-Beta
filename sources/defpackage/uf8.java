package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class uf8 extends kua {
    public int T;
    public boolean U;
    public int V;
    public final zf8 W;

    public uf8(zf8 zf8Var, Context context) {
        super(context, null);
        this.W = zf8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        tw3 tw3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean Q1 = ul.Q1();
        zf8 zf8Var = this.W;
        if (Q1) {
            zf8Var.h0 = (byte) 4;
        } else {
            Point point = ul.q;
            if (point.x > point.y) {
                zf8Var.h0 = (byte) 4;
            } else {
                zf8Var.h0 = (byte) 3;
            }
        }
        this.U = true;
        int M = ((size2 - ul.M(4.0f)) - ul.M(4.0f)) / zf8Var.h0;
        zf8Var.S = M;
        if (this.V != M) {
            this.V = M;
            ul.e3(new k58(this, (byte) 18));
        }
        boolean z = zf8Var.Z;
        vf8 vf8Var = zf8Var.N;
        if (z) {
            vf8Var.x1(1);
        } else {
            vf8Var.x1(Math.max(1, ((zf8Var.h0 - 1) * ul.M(2.0f)) + (zf8Var.S * zf8Var.h0)));
        }
        this.U = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (ul.M(20.0f) >= 0 && !ul.E && zf8Var.e0 != null && zf8Var.a0.getParent() == this) {
            size4 -= zf8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (J > ul.M(20.0f) && (tw3Var = zf8Var.e0) != null) {
            this.U = true;
            tw3Var.k();
            this.U = false;
        }
        tw3 tw3Var2 = zf8Var.e0;
        if (tw3Var2 != null && tw3Var2.e) {
            zf8Var.fragmentView.setTranslationY(0.0f);
            zf8Var.L.setTranslationY(0.0f);
            zf8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                tw3 tw3Var3 = zf8Var.e0;
                if (tw3Var3 != null && tw3Var3.n(childAt)) {
                    if (!ul.E && !ul.Q1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (ul.Q1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (ul.Q1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(f), getPaddingTop() + (i3 - ul.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - ul.m), 1073741824));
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
