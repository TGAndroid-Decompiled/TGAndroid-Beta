package defpackage;

import android.content.Context;
import android.view.View;
public final class jk6 extends uwa implements ct7 {
    public final ua9 a0;
    public boolean b0;
    public final lk6 c0;

    public jk6(lk6 lk6Var, Context context) {
        super(context, null);
        this.c0 = lk6Var;
        this.b0 = true;
        this.a0 = new ua9((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ek6 ek6Var;
        lk6 lk6Var = this.c0;
        try {
            if (view == lk6Var.U && (ek6Var = lk6Var.U0) != null && ek6Var.isAttachedToWindow()) {
                ch9 currentListView = lk6Var.U0.getCurrentListView();
                int top = lk6Var.U0.getTop();
                if (currentListView != null && top == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            ug4.g(th, true);
            nm.h3(new yy5(this, (byte) 19));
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
        lk6 lk6Var = this.c0;
        if (z) {
            lk6Var.v0(this.b0);
            this.b0 = false;
            return;
        }
        lk6Var.V0(true);
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk6.r(android.view.View, int, int, int[], int):void");
    }

    @Override
    public final void onStopNestedScroll(View view) {
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
