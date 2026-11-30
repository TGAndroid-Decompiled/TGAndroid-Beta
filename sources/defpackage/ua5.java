package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class ua5 extends ra9 {
    public final LongSparseIntArray f3;
    public final lb5 g3;

    public ua5(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = lb5Var;
        this.f3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua5.dispatchDraw(android.graphics.Canvas):void");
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
        bb5 bb5Var = this.g3.Q1;
        HashSet hashSet = bb5Var.I;
        lb5 lb5Var = bb5Var.L;
        HashSet hashSet2 = bb5Var.H;
        if (bb5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(bb5Var.q);
            hashSet.clear();
            hashSet.addAll(bb5Var.p);
            bb5Var.J = 0.0f;
            bb5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            ua5 ua5Var = lb5Var.J1;
            int childCount = ua5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = ua5Var.getChildAt(i6);
                ub9 H = ua5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    bb5Var.J = Math.max(bb5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    bb5Var.K = Math.min(bb5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            bb5Var.F = 0.0f;
            ua5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof sb5) {
                    sb5 sb5Var = (sb5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.g3.F0(sb5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
