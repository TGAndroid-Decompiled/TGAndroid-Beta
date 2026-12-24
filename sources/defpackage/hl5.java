package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class hl5 extends uo9 {
    public final LongSparseIntArray i3;
    public final yl5 j3;

    public hl5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.j3 = yl5Var;
        this.i3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.j3.L4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        ol5 ol5Var = this.j3.P1;
        HashSet hashSet = ol5Var.I;
        yl5 yl5Var = ol5Var.L;
        HashSet hashSet2 = ol5Var.H;
        if (ol5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(ol5Var.q);
            hashSet.clear();
            hashSet.addAll(ol5Var.p);
            ol5Var.J = 0.0f;
            ol5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            hl5 hl5Var = yl5Var.I1;
            int childCount = hl5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = hl5Var.getChildAt(i6);
                vp9 J = hl5Var.J(childAt);
                if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                    ol5Var.J = Math.max(ol5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    ol5Var.K = Math.min(ol5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            ol5Var.F = 0.0f;
            hl5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof fm5) {
                    fm5 fm5Var = (fm5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.j3.A0(fm5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
