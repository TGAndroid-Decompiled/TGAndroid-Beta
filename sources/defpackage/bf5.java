package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class bf5 extends ag9 {
    public final LongSparseIntArray g3;
    public final sf5 h3;

    public bf5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h3 = sf5Var;
        this.g3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf5.dispatchDraw(android.graphics.Canvas):void");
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
        if5 if5Var = this.h3.M1;
        HashSet hashSet = if5Var.I;
        sf5 sf5Var = if5Var.L;
        HashSet hashSet2 = if5Var.H;
        if (if5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(if5Var.q);
            hashSet.clear();
            hashSet.addAll(if5Var.p);
            if5Var.J = 0.0f;
            if5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            bf5 bf5Var = sf5Var.F1;
            int childCount = bf5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = bf5Var.getChildAt(i6);
                bh9 I = bf5Var.I(childAt);
                if (I != null && (i5 = I.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(I)) {
                    if5Var.J = Math.max(if5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    if5Var.K = Math.min(if5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            if5Var.F = 0.0f;
            bf5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof zf5) {
                    zf5 zf5Var = (zf5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.h3.z0(zf5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
