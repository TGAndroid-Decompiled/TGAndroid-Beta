package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class mg1 extends ug1 {
    public final gyc n0;
    public final wg1 o0;

    public mg1(wg1 wg1Var, Context context) {
        super(wg1Var, context);
        this.o0 = wg1Var;
        this.n0 = new gyc();
    }

    @Override
    public final void T(Drawable drawable) {
        if (drawable instanceof lj7) {
            ((lj7) drawable).o();
        }
        gyc gycVar = this.n0;
        f15 c = gycVar.c(drawable);
        gycVar.a(c);
        Typeface typeface = hm.a;
        wg1 wg1Var = this.o0;
        wg1Var.a.a = c;
        i02 i02Var = wg1Var.X;
        if (i02Var != null) {
            i02Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        bj4 bj4Var = bj4.f;
        if (bj4Var != null && bj4Var.a) {
            tc0 tc0Var = (tc0) bj4.t().d;
            if (tc0Var != null) {
                tc0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null && s67Var.g4() && s67Var.T != 0) {
            long B0 = s67.B0(s67Var.k);
            wg1 wg1Var = this.o0;
            if (B0 == (-wg1Var.f.id)) {
                MediaController.z().s0(wg1Var.N0(false), wg1Var.f0, wg1Var.e0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        wg1 wg1Var = this.o0;
        f15 f15Var = wg1Var.a.a;
        if (f15Var instanceof g15) {
            ((g15) f15Var).b(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) wg1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) wg1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) wg1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) wg1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt != wg1Var.w && childAt != wg1Var.n) {
                        if (childAt == wg1Var.I) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                        } else {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(hm.L(10.0f), View.MeasureSpec.getSize(i2)) + (wg1Var.e << 1), 1073741824));
                    }
                }
            }
        }
    }
}
