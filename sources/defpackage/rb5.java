package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class rb5 extends qb9 {
    public final LongSparseIntArray f3;
    public final jc5 g3;

    public rb5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = jc5Var;
        this.f3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb5.dispatchDraw(android.graphics.Canvas):void");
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
        zb5 zb5Var = this.g3.M1;
        HashSet hashSet = zb5Var.I;
        jc5 jc5Var = zb5Var.L;
        HashSet hashSet2 = zb5Var.H;
        if (zb5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(zb5Var.q);
            hashSet.clear();
            hashSet.addAll(zb5Var.p);
            zb5Var.J = 0.0f;
            zb5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            rb5 rb5Var = jc5Var.F1;
            int childCount = rb5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = rb5Var.getChildAt(i6);
                vc9 H = rb5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    zb5Var.J = Math.max(zb5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    zb5Var.K = Math.min(zb5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            zb5Var.F = 0.0f;
            rb5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof qc5) {
                    qc5 qc5Var = (qc5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.g3.z0(qc5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
