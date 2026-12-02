package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class mc5 extends mc9 {
    public final LongSparseIntArray f3;
    public final ed5 g3;

    public mc5(ed5 ed5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = ed5Var;
        this.f3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc5.dispatchDraw(android.graphics.Canvas):void");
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
        uc5 uc5Var = this.g3.M1;
        HashSet hashSet = uc5Var.I;
        ed5 ed5Var = uc5Var.L;
        HashSet hashSet2 = uc5Var.H;
        if (uc5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(uc5Var.q);
            hashSet.clear();
            hashSet.addAll(uc5Var.p);
            uc5Var.J = 0.0f;
            uc5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            mc5 mc5Var = ed5Var.F1;
            int childCount = mc5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = mc5Var.getChildAt(i6);
                pd9 H = mc5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    uc5Var.J = Math.max(uc5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    uc5Var.K = Math.min(uc5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            uc5Var.F = 0.0f;
            mc5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof ld5) {
                    ld5 ld5Var = (ld5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.g3.z0(ld5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
