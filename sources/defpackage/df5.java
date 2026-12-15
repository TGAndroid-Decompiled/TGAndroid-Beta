package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class df5 extends dg9 {
    public final LongSparseIntArray g3;
    public final uf5 h3;

    public df5(uf5 uf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h3 = uf5Var;
        this.g3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df5.dispatchDraw(android.graphics.Canvas):void");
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
        kf5 kf5Var = this.h3.M1;
        HashSet hashSet = kf5Var.I;
        uf5 uf5Var = kf5Var.L;
        HashSet hashSet2 = kf5Var.H;
        if (kf5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(kf5Var.q);
            hashSet.clear();
            hashSet.addAll(kf5Var.p);
            kf5Var.J = 0.0f;
            kf5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            df5 df5Var = uf5Var.F1;
            int childCount = df5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = df5Var.getChildAt(i6);
                eh9 I = df5Var.I(childAt);
                if (I != null && (i5 = I.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(I)) {
                    kf5Var.J = Math.max(kf5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    kf5Var.K = Math.min(kf5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            kf5Var.F = 0.0f;
            df5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof bg5) {
                    bg5 bg5Var = (bg5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.h3.z0(bg5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
