package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class ef5 extends eg9 {
    public final LongSparseIntArray g3;
    public final vf5 h3;

    public ef5(vf5 vf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h3 = vf5Var;
        this.g3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef5.dispatchDraw(android.graphics.Canvas):void");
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
        lf5 lf5Var = this.h3.M1;
        HashSet hashSet = lf5Var.I;
        vf5 vf5Var = lf5Var.L;
        HashSet hashSet2 = lf5Var.H;
        if (lf5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(lf5Var.q);
            hashSet.clear();
            hashSet.addAll(lf5Var.p);
            lf5Var.J = 0.0f;
            lf5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            ef5 ef5Var = vf5Var.F1;
            int childCount = ef5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = ef5Var.getChildAt(i6);
                fh9 I = ef5Var.I(childAt);
                if (I != null && (i5 = I.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(I)) {
                    lf5Var.J = Math.max(lf5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    lf5Var.K = Math.min(lf5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            lf5Var.F = 0.0f;
            ef5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof cg5) {
                    cg5 cg5Var = (cg5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.h3.z0(cg5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
