package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ng1 extends vg1 {
    public final n1d r0;
    public final xg1 s0;

    public ng1(xg1 xg1Var, Context context) {
        super(xg1Var, context);
        this.s0 = xg1Var;
        this.r0 = new n1d();
    }

    @Override
    public final void U(Drawable drawable) {
        n1d n1dVar = this.r0;
        w25 c = n1dVar.c(drawable);
        n1dVar.a(c);
        Typeface typeface = ol.a;
        xg1 xg1Var = this.s0;
        xg1Var.a.a = c;
        k02 k02Var = xg1Var.X;
        if (k02Var != null) {
            k02Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        qk4 qk4Var = qk4.f;
        if (qk4Var != null && qk4Var.a) {
            qc0 qc0Var = (qc0) qk4.t().d;
            if (qc0Var != null) {
                qc0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t87 t87Var = MediaController.y().v0;
        if (t87Var != null && t87Var.g4() && t87Var.T != 0) {
            long B0 = t87.B0(t87Var.k);
            xg1 xg1Var = this.s0;
            if (B0 == (-xg1Var.f.id)) {
                MediaController.y().r0(xg1Var.N0(false), xg1Var.f0, xg1Var.e0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        xg1 xg1Var = this.s0;
        w25 w25Var = xg1Var.a.a;
        if (w25Var instanceof x25) {
            ((x25) w25Var).b(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) xg1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) xg1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) xg1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) xg1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt != xg1Var.w && childAt != xg1Var.n) {
                        if (childAt == xg1Var.I) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                        } else {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(ol.M(10.0f), View.MeasureSpec.getSize(i2)) + (xg1Var.e << 1), 1073741824));
                    }
                }
            }
        }
    }
}
