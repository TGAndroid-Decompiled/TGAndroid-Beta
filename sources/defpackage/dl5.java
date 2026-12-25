package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class dl5 extends un9 {
    public final LongSparseIntArray i3;
    public final ul5 j3;

    public dl5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.j3 = ul5Var;
        this.i3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.j3.L4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        kl5 kl5Var = this.j3.P1;
        HashSet hashSet = kl5Var.I;
        ul5 ul5Var = kl5Var.L;
        HashSet hashSet2 = kl5Var.H;
        if (kl5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(kl5Var.q);
            hashSet.clear();
            hashSet.addAll(kl5Var.p);
            kl5Var.J = 0.0f;
            kl5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            dl5 dl5Var = ul5Var.I1;
            int childCount = dl5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = dl5Var.getChildAt(i6);
                vo9 J = dl5Var.J(childAt);
                if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                    kl5Var.J = Math.max(kl5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    kl5Var.K = Math.min(kl5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            kl5Var.F = 0.0f;
            dl5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof bm5) {
                    bm5 bm5Var = (bm5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.j3.A0(bm5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
