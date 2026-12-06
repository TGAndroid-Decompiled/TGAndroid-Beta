package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class bd5 extends ce9 {
    public final LongSparseIntArray g3;
    public final td5 h3;

    public bd5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h3 = td5Var;
        this.g3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd5.dispatchDraw(android.graphics.Canvas):void");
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
        jd5 jd5Var = this.h3.M1;
        HashSet hashSet = jd5Var.I;
        td5 td5Var = jd5Var.L;
        HashSet hashSet2 = jd5Var.H;
        if (jd5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(jd5Var.q);
            hashSet.clear();
            hashSet.addAll(jd5Var.p);
            jd5Var.J = 0.0f;
            jd5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            bd5 bd5Var = td5Var.F1;
            int childCount = bd5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = bd5Var.getChildAt(i6);
                ef9 H = bd5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    jd5Var.J = Math.max(jd5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    jd5Var.K = Math.min(jd5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            jd5Var.F = 0.0f;
            bd5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof ae5) {
                    ae5 ae5Var = (ae5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.h3.z0(ae5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
