package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class lc5 extends lc9 {
    public final LongSparseIntArray f3;
    public final dd5 g3;

    public lc5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = dd5Var;
        this.f3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.g3.I4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        tc5 tc5Var = this.g3.M1;
        HashSet hashSet = tc5Var.I;
        dd5 dd5Var = tc5Var.L;
        HashSet hashSet2 = tc5Var.H;
        if (tc5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(tc5Var.q);
            hashSet.clear();
            hashSet.addAll(tc5Var.p);
            tc5Var.J = 0.0f;
            tc5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            lc5 lc5Var = dd5Var.F1;
            int childCount = lc5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = lc5Var.getChildAt(i6);
                od9 H = lc5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    tc5Var.J = Math.max(tc5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    tc5Var.K = Math.min(tc5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            tc5Var.F = 0.0f;
            lc5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof kd5) {
                    kd5 kd5Var = (kd5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.g3.z0(kd5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
