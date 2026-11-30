package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class q95 extends l99 {
    public final LongSparseIntArray f3;
    public final ha5 g3;

    public q95(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = ha5Var;
        this.f3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q95.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.g3.M4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        x95 x95Var = this.g3.Q1;
        HashSet hashSet = x95Var.I;
        ha5 ha5Var = x95Var.L;
        HashSet hashSet2 = x95Var.H;
        if (x95Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(x95Var.q);
            hashSet.clear();
            hashSet.addAll(x95Var.p);
            x95Var.J = 0.0f;
            x95Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            q95 q95Var = ha5Var.J1;
            int childCount = q95Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = q95Var.getChildAt(i6);
                na9 H = q95Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    x95Var.J = Math.max(x95Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    x95Var.K = Math.min(x95Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            x95Var.F = 0.0f;
            q95Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof oa5) {
                    oa5 oa5Var = (oa5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.g3.F0(oa5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
