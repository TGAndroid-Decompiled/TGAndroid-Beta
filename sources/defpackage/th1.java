package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class th1 extends ai1 {
    public final kgd b0;
    public final ci1 c0;

    public th1(ci1 ci1Var, Context context) {
        super(ci1Var, context);
        this.c0 = ci1Var;
        this.b0 = new kgd();
    }

    @Override
    public final void M(Drawable drawable) {
        kgd kgdVar = this.b0;
        t95 c = kgdVar.c(drawable);
        kgdVar.a(c);
        Typeface typeface = cm.a;
        ci1 ci1Var = this.c0;
        ci1Var.a.a = c;
        s12 s12Var = ci1Var.a0;
        if (s12Var != null) {
            s12Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        pp4 pp4Var = pp4.f;
        if (pp4Var != null && pp4Var.a) {
            nd0 nd0Var = (nd0) pp4.p().d;
            if (nd0Var != null) {
                nd0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null && ug7Var.l4() && ug7Var.T != 0) {
            long B0 = ug7.B0(ug7Var.k);
            ci1 ci1Var = this.c0;
            if (B0 == (-ci1Var.f.id)) {
                MediaController.x().o0(ci1Var.V0(false), ci1Var.i0, ci1Var.h0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ci1 ci1Var = this.c0;
        t95 t95Var = ci1Var.a.a;
        if (t95Var instanceof x95) {
            x95 x95Var = (x95) t95Var;
            x95Var.h = size;
            x95Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        measureChildWithMargins(ci1.g0(ci1Var), i, 0, i2, 0);
        int measuredHeight = ci1.h0(ci1Var).getMeasuredHeight();
        if (ci1.r0(ci1Var).getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8 && childAt != ci1.D0(ci1Var)) {
                if (childAt != ci1Var.w && childAt != ci1Var.n) {
                    if (childAt == ci1Var.L) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(cm.M(10.0f), View.MeasureSpec.getSize(i2)) + (ci1Var.e << 1), 1073741824));
                }
            }
        }
    }
}
