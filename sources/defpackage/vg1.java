package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class vg1 extends dh1 {
    public final v3d U;
    public final fh1 V;

    public vg1(fh1 fh1Var, Context context) {
        super(fh1Var, context);
        this.V = fh1Var;
        this.U = new v3d();
    }

    @Override
    public final void N(Drawable drawable) {
        v3d v3dVar = this.U;
        q45 c = v3dVar.c(drawable);
        v3dVar.a(c);
        Typeface typeface = am.a;
        fh1 fh1Var = this.V;
        fh1Var.a.a = c;
        q02 q02Var = fh1Var.X;
        if (q02Var != null) {
            q02Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        hl4 hl4Var = hl4.f;
        if (hl4Var != null && hl4Var.a) {
            bd0 bd0Var = (bd0) hl4.t().d;
            if (bd0Var != null) {
                bd0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null && ca7Var.h4() && ca7Var.T != 0) {
            long B0 = ca7.B0(ca7Var.k);
            fh1 fh1Var = this.V;
            if (B0 == (-fh1Var.f.id)) {
                MediaController.y().p0(fh1Var.O0(false), fh1Var.f0, fh1Var.e0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        fh1 fh1Var = this.V;
        q45 q45Var = fh1Var.a.a;
        if (q45Var instanceof r45) {
            ((r45) q45Var).c(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) fh1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) fh1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) fh1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) fh1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt != fh1Var.w && childAt != fh1Var.n) {
                        if (childAt == fh1Var.I) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                        } else {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(am.M(10.0f), View.MeasureSpec.getSize(i2)) + (fh1Var.e << 1), 1073741824));
                    }
                }
            }
        }
    }
}
