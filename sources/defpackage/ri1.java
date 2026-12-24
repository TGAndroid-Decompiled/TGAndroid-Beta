package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class ri1 extends yi1 {
    public final zid b0;
    public final aj1 c0;

    public ri1(aj1 aj1Var, Context context) {
        super(aj1Var, context);
        this.c0 = aj1Var;
        this.b0 = new zid();
    }

    @Override
    public final void M(Drawable drawable) {
        zid zidVar = this.b0;
        cb5 c = zidVar.c(drawable);
        zidVar.a(c);
        Typeface typeface = cn.a;
        aj1 aj1Var = this.c0;
        aj1Var.a.a = c;
        p22 p22Var = aj1Var.a0;
        if (p22Var != null) {
            p22Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vq4 vq4Var = vq4.f;
        if (vq4Var != null && vq4Var.a) {
            ne0 ne0Var = (ne0) vq4.q().d;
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
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null && fi7Var.s4() && fi7Var.T != 0) {
            long E0 = fi7.E0(fi7Var.k);
            aj1 aj1Var = this.c0;
            if (E0 == (-aj1Var.f.id)) {
                MediaController.x().o0(aj1Var.V0(false), aj1Var.i0, aj1Var.h0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ri1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        aj1 aj1Var = this.c0;
        cb5 cb5Var = aj1Var.a.a;
        if (cb5Var instanceof gb5) {
            gb5 gb5Var = (gb5) cb5Var;
            gb5Var.h = size;
            gb5Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        measureChildWithMargins(aj1.g0(aj1Var), i, 0, i2, 0);
        int measuredHeight = aj1.h0(aj1Var).getMeasuredHeight();
        if (aj1.r0(aj1Var).getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8 && childAt != aj1.D0(aj1Var)) {
                if (childAt != aj1Var.w && childAt != aj1Var.n) {
                    if (childAt == aj1Var.L) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(10.0f), View.MeasureSpec.getSize(i2)) + (aj1Var.e << 1), 1073741824));
                }
            }
        }
    }
}
