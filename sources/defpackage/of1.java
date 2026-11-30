package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class of1 extends wf1 {
    public final wxc h0;
    public final yf1 i0;

    public of1(yf1 yf1Var, Context context) {
        super(yf1Var, context);
        this.i0 = yf1Var;
        this.h0 = new wxc();
    }

    @Override
    public final void T(Drawable drawable) {
        if (drawable instanceof pi7) {
            ((pi7) drawable).o();
        }
        wxc wxcVar = this.h0;
        j05 c = wxcVar.c(drawable);
        wxcVar.a(c);
        Typeface typeface = gl.a;
        yf1 yf1Var = this.i0;
        yf1Var.a.a = c;
        mz1 mz1Var = yf1Var.X;
        if (mz1Var != null) {
            mz1Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        si4 si4Var = si4.f;
        if (si4Var != null && si4Var.a) {
            tb0 tb0Var = (tb0) si4.r().d;
            if (tb0Var != null) {
                tb0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null && y57Var.g4() && y57Var.T != 0) {
            long B0 = y57.B0(y57Var.k);
            yf1 yf1Var = this.i0;
            if (B0 == (-yf1Var.f.id)) {
                MediaController.z().t0(yf1Var.M0(false), yf1Var.f0, yf1Var.e0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        yf1 yf1Var = this.i0;
        j05 j05Var = yf1Var.a.a;
        if (j05Var instanceof k05) {
            ((k05) j05Var).b(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) yf1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) yf1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) yf1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) yf1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt != yf1Var.w && childAt != yf1Var.n) {
                        if (childAt == yf1Var.I) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                        } else {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), View.MeasureSpec.getSize(i2)) + (yf1Var.e << 1), 1073741824));
                    }
                }
            }
        }
    }
}
