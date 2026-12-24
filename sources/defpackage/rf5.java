package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class rf5 extends bi9 {
    public final LongSparseIntArray f3;
    public final jg5 g3;

    public rf5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = jg5Var;
        this.f3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf5.dispatchDraw(android.graphics.Canvas):void");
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
        zf5 zf5Var = this.g3.M1;
        HashSet hashSet = zf5Var.I;
        jg5 jg5Var = zf5Var.L;
        HashSet hashSet2 = zf5Var.H;
        if (zf5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(zf5Var.q);
            hashSet.clear();
            hashSet.addAll(zf5Var.p);
            zf5Var.J = 0.0f;
            zf5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            rf5 rf5Var = jg5Var.F1;
            int childCount = rf5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = rf5Var.getChildAt(i6);
                cj9 J = rf5Var.J(childAt);
                if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                    zf5Var.J = Math.max(zf5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    zf5Var.K = Math.min(zf5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            zf5Var.F = 0.0f;
            rf5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof qg5) {
                    qg5 qg5Var = (qg5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.g3.A0(qg5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
