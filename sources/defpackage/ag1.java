package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ag1 extends ig1 {
    public final r0d n0;
    public final kg1 o0;

    public ag1(kg1 kg1Var, Context context) {
        super(kg1Var, context);
        this.o0 = kg1Var;
        this.n0 = new r0d();
    }

    @Override
    public final void T(Drawable drawable) {
        if (drawable instanceof tk7) {
            ((tk7) drawable).o();
        }
        r0d r0dVar = this.n0;
        c25 c = r0dVar.c(drawable);
        r0dVar.a(c);
        Typeface typeface = gl.a;
        kg1 kg1Var = this.o0;
        kg1Var.a.a = c;
        xz1 xz1Var = kg1Var.X;
        if (xz1Var != null) {
            xz1Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wj4 wj4Var = wj4.f;
        if (wj4Var != null && wj4Var.a) {
            dc0 dc0Var = (dc0) wj4.t().d;
            if (dc0Var != null) {
                dc0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null && a87Var.g4() && a87Var.T != 0) {
            long B0 = a87.B0(a87Var.k);
            kg1 kg1Var = this.o0;
            if (B0 == (-kg1Var.f.id)) {
                MediaController.z().s0(kg1Var.M0(false), kg1Var.f0, kg1Var.e0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        kg1 kg1Var = this.o0;
        c25 c25Var = kg1Var.a.a;
        if (c25Var instanceof d25) {
            ((d25) c25Var).b(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) kg1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) kg1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) kg1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) kg1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt != kg1Var.w && childAt != kg1Var.n) {
                        if (childAt == kg1Var.I) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                        } else {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), View.MeasureSpec.getSize(i2)) + (kg1Var.e << 1), 1073741824));
                    }
                }
            }
        }
    }
}
