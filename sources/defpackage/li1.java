package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class li1 extends si1 {
    public final g2f b0;
    public final ui1 c0;

    public li1(ui1 ui1Var, Context context) {
        super(ui1Var, context);
        this.c0 = ui1Var;
        this.b0 = new g2f();
    }

    @Override
    public final void M(Drawable drawable) {
        g2f g2fVar = this.b0;
        wa5 c = g2fVar.c(drawable);
        g2fVar.a(c);
        Typeface typeface = an.a;
        ui1 ui1Var = this.c0;
        ui1Var.a.a = c;
        i22 i22Var = ui1Var.a0;
        if (i22Var != null) {
            i22Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        mq4 mq4Var = mq4.f;
        if (mq4Var != null && mq4Var.a) {
            le0 le0Var = (le0) mq4.p().d;
            if (le0Var != null) {
                le0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null && vh7Var.s4() && vh7Var.T != 0) {
            long E0 = vh7.E0(vh7Var.k);
            ui1 ui1Var = this.c0;
            if (E0 == (-ui1Var.f.id)) {
                MediaController.x().o0(ui1Var.V0(false), ui1Var.i0, ui1Var.h0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ui1 ui1Var = this.c0;
        wa5 wa5Var = ui1Var.a.a;
        if (wa5Var instanceof ab5) {
            ab5 ab5Var = (ab5) wa5Var;
            ab5Var.h = size;
            ab5Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        measureChildWithMargins(ui1.h0(ui1Var), i, 0, i2, 0);
        int measuredHeight = ui1.i0(ui1Var).getMeasuredHeight();
        if (ui1.s0(ui1Var).getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8 && childAt != ui1.D0(ui1Var)) {
                if (childAt != ui1Var.w && childAt != ui1Var.n) {
                    if (childAt == ui1Var.L) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(an.M(10.0f), View.MeasureSpec.getSize(i2)) + (ui1Var.e << 1), 1073741824));
                }
            }
        }
    }
}
