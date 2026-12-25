package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class pi1 extends wi1 {
    public final phd b0;
    public final yi1 c0;

    public pi1(yi1 yi1Var, Context context) {
        super(yi1Var, context);
        this.c0 = yi1Var;
        this.b0 = new phd();
    }

    @Override
    public final void M(Drawable drawable) {
        phd phdVar = this.b0;
        ab5 c = phdVar.c(drawable);
        phdVar.a(c);
        Typeface typeface = cn.a;
        yi1 yi1Var = this.c0;
        yi1Var.a.a = c;
        n22 n22Var = yi1Var.a0;
        if (n22Var != null) {
            n22Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        tq4 tq4Var = tq4.f;
        if (tq4Var != null && tq4Var.a) {
            ne0 ne0Var = (ne0) tq4.q().d;
            if (ne0Var != null) {
                ne0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null && qh7Var.s4() && qh7Var.T != 0) {
            long E0 = qh7.E0(qh7Var.k);
            yi1 yi1Var = this.c0;
            if (E0 == (-yi1Var.f.id)) {
                MediaController.x().o0(yi1Var.V0(false), yi1Var.i0, yi1Var.h0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pi1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        yi1 yi1Var = this.c0;
        ab5 ab5Var = yi1Var.a.a;
        if (ab5Var instanceof eb5) {
            eb5 eb5Var = (eb5) ab5Var;
            eb5Var.h = size;
            eb5Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        measureChildWithMargins(yi1.g0(yi1Var), i, 0, i2, 0);
        int measuredHeight = yi1.h0(yi1Var).getMeasuredHeight();
        if (yi1.r0(yi1Var).getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8 && childAt != yi1.D0(yi1Var)) {
                if (childAt != yi1Var.w && childAt != yi1Var.n) {
                    if (childAt == yi1Var.L) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(10.0f), View.MeasureSpec.getSize(i2)) + (yi1Var.e << 1), 1073741824));
                }
            }
        }
    }
}
