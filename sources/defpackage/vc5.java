package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class vc5 extends td9 {
    public final LongSparseIntArray f3;
    public final nd5 g3;

    public vc5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = nd5Var;
        this.f3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc5.dispatchDraw(android.graphics.Canvas):void");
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
        dd5 dd5Var = this.g3.M1;
        HashSet hashSet = dd5Var.I;
        nd5 nd5Var = dd5Var.L;
        HashSet hashSet2 = dd5Var.H;
        if (dd5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(dd5Var.q);
            hashSet.clear();
            hashSet.addAll(dd5Var.p);
            dd5Var.J = 0.0f;
            dd5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            vc5 vc5Var = nd5Var.F1;
            int childCount = vc5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = vc5Var.getChildAt(i6);
                ue9 H = vc5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    dd5Var.J = Math.max(dd5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    dd5Var.K = Math.min(dd5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            dd5Var.F = 0.0f;
            vc5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof ud5) {
                    ud5 ud5Var = (ud5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.g3.z0(ud5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
