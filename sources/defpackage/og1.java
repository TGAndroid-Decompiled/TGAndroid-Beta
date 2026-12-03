package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class og1 extends wg1 {
    public final n1d r0;
    public final yg1 s0;

    public og1(yg1 yg1Var, Context context) {
        super(yg1Var, context);
        this.s0 = yg1Var;
        this.r0 = new n1d();
    }

    @Override
    public final void U(Drawable drawable) {
        n1d n1dVar = this.r0;
        x25 c = n1dVar.c(drawable);
        n1dVar.a(c);
        Typeface typeface = pl.a;
        yg1 yg1Var = this.s0;
        yg1Var.a.a = c;
        l02 l02Var = yg1Var.X;
        if (l02Var != null) {
            l02Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        qk4 qk4Var = qk4.f;
        if (qk4Var != null && qk4Var.a) {
            rc0 rc0Var = (rc0) qk4.t().d;
            if (rc0Var != null) {
                rc0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null && u87Var.h4() && u87Var.T != 0) {
            long B0 = u87.B0(u87Var.k);
            yg1 yg1Var = this.s0;
            if (B0 == (-yg1Var.f.id)) {
                MediaController.z().s0(yg1Var.N0(false), yg1Var.f0, yg1Var.e0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        yg1 yg1Var = this.s0;
        x25 x25Var = yg1Var.a.a;
        if (x25Var instanceof y25) {
            ((y25) x25Var).b(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) yg1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) yg1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) yg1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) yg1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt != yg1Var.w && childAt != yg1Var.n) {
                        if (childAt == yg1Var.I) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                        } else {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(pl.M(10.0f), View.MeasureSpec.getSize(i2)) + (yg1Var.e << 1), 1073741824));
                    }
                }
            }
        }
    }
}
