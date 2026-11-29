package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class la5 extends u99 {
    public final LongSparseIntArray f3;
    public final db5 g3;

    public la5(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = db5Var;
        this.f3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.g3.M4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        ta5 ta5Var = this.g3.Q1;
        HashSet hashSet = ta5Var.I;
        db5 db5Var = ta5Var.L;
        HashSet hashSet2 = ta5Var.H;
        if (ta5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(ta5Var.q);
            hashSet.clear();
            hashSet.addAll(ta5Var.p);
            ta5Var.J = 0.0f;
            ta5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            la5 la5Var = db5Var.J1;
            int childCount = la5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = la5Var.getChildAt(i6);
                xa9 H = la5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    ta5Var.J = Math.max(ta5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    ta5Var.K = Math.min(ta5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            ta5Var.F = 0.0f;
            la5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof kb5) {
                    kb5 kb5Var = (kb5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.g3.F0(kb5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
