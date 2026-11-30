package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class eb8 extends jpa {
    public int g0;
    public boolean h0;
    public int i0;
    public final jb8 j0;

    public eb8(jb8 jb8Var, Context context) {
        super(context, null);
        this.j0 = jb8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        su3 su3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean P1 = gl.P1();
        jb8 jb8Var = this.j0;
        if (P1) {
            jb8Var.h0 = (byte) 4;
        } else {
            Point point = gl.q;
            if (point.x > point.y) {
                jb8Var.h0 = (byte) 4;
            } else {
                jb8Var.h0 = (byte) 3;
            }
        }
        this.h0 = true;
        int M = ((size2 - gl.M(4.0f)) - gl.M(4.0f)) / jb8Var.h0;
        jb8Var.S = M;
        if (this.i0 != M) {
            this.i0 = M;
            gl.d3(new h58(this, (byte) 9));
        }
        boolean z = jb8Var.Z;
        fb8 fb8Var = jb8Var.N;
        if (z) {
            fb8Var.x1(1);
        } else {
            fb8Var.x1(Math.max(1, ((jb8Var.h0 - 1) * gl.M(2.0f)) + (jb8Var.S * jb8Var.h0)));
        }
        this.h0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int Q = Q();
        if (gl.M(20.0f) >= 0 && !gl.E && jb8Var.e0 != null && jb8Var.a0.getParent() == this) {
            size4 -= jb8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (Q > gl.M(20.0f) && (su3Var = jb8Var.e0) != null) {
            this.h0 = true;
            su3Var.j();
            this.h0 = false;
        }
        su3 su3Var2 = jb8Var.e0;
        if (su3Var2 != null && su3Var2.e) {
            jb8Var.fragmentView.setTranslationY(0.0f);
            jb8Var.L.setTranslationY(0.0f);
            jb8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                su3 su3Var3 = jb8Var.e0;
                if (su3Var3 != null && su3Var3.l(childAt)) {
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
        if (this.h0) {
            return;
        }
        super.requestLayout();
    }
}
