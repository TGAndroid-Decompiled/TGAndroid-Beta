package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class tg1 extends bh1 {
    public final k3d U;
    public final dh1 V;

    public tg1(dh1 dh1Var, Context context) {
        super(dh1Var, context);
        this.V = dh1Var;
        this.U = new k3d();
    }

    @Override
    public final void N(Drawable drawable) {
        k3d k3dVar = this.U;
        l35 c = k3dVar.c(drawable);
        k3dVar.a(c);
        Typeface typeface = ul.a;
        dh1 dh1Var = this.V;
        dh1Var.a.a = c;
        p02 p02Var = dh1Var.X;
        if (p02Var != null) {
            p02Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dl4 dl4Var = dl4.f;
        if (dl4Var != null && dl4Var.a) {
            wc0 wc0Var = (wc0) dl4.t().d;
            if (wc0Var != null) {
                wc0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null && k97Var.h4() && k97Var.T != 0) {
            long B0 = k97.B0(k97Var.k);
            dh1 dh1Var = this.V;
            if (B0 == (-dh1Var.f.id)) {
                MediaController.z().s0(dh1Var.N0(false), dh1Var.f0, dh1Var.e0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        dh1 dh1Var = this.V;
        l35 l35Var = dh1Var.a.a;
        if (l35Var instanceof m35) {
            ((m35) l35Var).c(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) dh1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) dh1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) dh1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) dh1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt != dh1Var.w && childAt != dh1Var.n) {
                        if (childAt == dh1Var.I) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                        } else {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(ul.M(10.0f), View.MeasureSpec.getSize(i2)) + (dh1Var.e << 1), 1073741824));
                    }
                }
            }
        }
    }
}
