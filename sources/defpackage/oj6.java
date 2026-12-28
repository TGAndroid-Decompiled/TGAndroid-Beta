package defpackage;

import android.content.Context;
import android.view.View;
public final class oj6 extends zua implements xr7 {
    public final b99 a0;
    public boolean b0;
    public final qj6 c0;

    public oj6(qj6 qj6Var, Context context) {
        super(context, null);
        this.c0 = qj6Var;
        this.b0 = true;
        this.a0 = new b99((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        jj6 jj6Var;
        qj6 qj6Var = this.c0;
        try {
            if (view == qj6Var.U && (jj6Var = qj6Var.U0) != null && jj6Var.isAttachedToWindow()) {
                kf9 currentListView = qj6Var.U0.getCurrentListView();
                int top = qj6Var.U0.getTop();
                if (currentListView != null && top == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            tg4.g(th, true);
            nm.h3(new xy5(this, (byte) 17));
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
        qj6 qj6Var = this.c0;
        if (z) {
            qj6Var.v0(this.b0);
            this.b0 = false;
            return;
        }
        qj6Var.V0(true);
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj6.r(android.view.View, int, int, int[], int):void");
    }

    @Override
    public final void onStopNestedScroll(View view) {
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
