package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class ge5 extends hf9 {
    public final LongSparseIntArray g3;
    public final xe5 h3;

    public ge5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h3 = xe5Var;
        this.g3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.h3.I4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        ne5 ne5Var = this.h3.M1;
        HashSet hashSet = ne5Var.I;
        xe5 xe5Var = ne5Var.L;
        HashSet hashSet2 = ne5Var.H;
        if (ne5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(ne5Var.q);
            hashSet.clear();
            hashSet.addAll(ne5Var.p);
            ne5Var.J = 0.0f;
            ne5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            ge5 ge5Var = xe5Var.F1;
            int childCount = ge5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = ge5Var.getChildAt(i6);
                ig9 H = ge5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    ne5Var.J = Math.max(ne5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    ne5Var.K = Math.min(ne5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            ne5Var.F = 0.0f;
            ge5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof ef5) {
                    ef5 ef5Var = (ef5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.h3.z0(ef5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
