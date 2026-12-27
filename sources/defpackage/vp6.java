package defpackage;

import android.content.Context;
import android.view.View;
public final class vp6 extends b6b implements dz7 {
    public final ai9 a0;
    public boolean b0;
    public final xp6 c0;

    public vp6(xp6 xp6Var, Context context) {
        super(context, null);
        this.c0 = xp6Var;
        this.b0 = true;
        this.a0 = new ai9((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        qp6 qp6Var;
        xp6 xp6Var = this.c0;
        try {
            if (view == xp6Var.U && (qp6Var = xp6Var.U0) != null && qp6Var.isAttachedToWindow()) {
                oo9 currentListView = xp6Var.U0.getCurrentListView();
                int top = xp6Var.U0.getTop();
                if (currentListView != null && top == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            mk4.g(th, true);
            an.h3(new m46(this, (byte) 15));
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if (this.c0.U0 != null && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        xp6 xp6Var = this.c0;
        if (z) {
            xp6Var.v0(this.b0);
            this.b0 = false;
            return;
        }
        xp6Var.V0(true);
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp6.r(android.view.View, int, int, int[], int):void");
    }

    @Override
    public final void onStopNestedScroll(View view) {
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
