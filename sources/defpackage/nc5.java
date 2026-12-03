package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class nc5 extends mc9 {
    public final LongSparseIntArray f3;
    public final fd5 g3;

    public nc5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = fd5Var;
        this.f3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc5.dispatchDraw(android.graphics.Canvas):void");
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
        vc5 vc5Var = this.g3.M1;
        HashSet hashSet = vc5Var.I;
        fd5 fd5Var = vc5Var.L;
        HashSet hashSet2 = vc5Var.H;
        if (vc5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(vc5Var.q);
            hashSet.clear();
            hashSet.addAll(vc5Var.p);
            vc5Var.J = 0.0f;
            vc5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            nc5 nc5Var = fd5Var.F1;
            int childCount = nc5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = nc5Var.getChildAt(i6);
                pd9 H = nc5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    vc5Var.J = Math.max(vc5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    vc5Var.K = Math.min(vc5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            vc5Var.F = 0.0f;
            nc5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof md5) {
                    md5 md5Var = (md5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.g3.z0(md5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
