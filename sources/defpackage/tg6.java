package defpackage;

import android.content.Context;
import android.view.View;
public final class tg6 extends cqa implements wo7 {
    public final n59 a0;
    public boolean b0;
    public final vg6 c0;

    public tg6(vg6 vg6Var, Context context) {
        super(context, null);
        this.c0 = vg6Var;
        this.b0 = true;
        this.a0 = new n59((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        og6 og6Var;
        vg6 vg6Var = this.c0;
        try {
            if (view == vg6Var.U && (og6Var = vg6Var.U0) != null && og6Var.isAttachedToWindow()) {
                rb9 currentListView = vg6Var.U0.getCurrentListView();
                int top = vg6Var.U0.getTop();
                if (currentListView != null && top == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            qe4.g(th, true);
            pm.h3(new zv5(this, (byte) 16));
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
        vg6 vg6Var = this.c0;
        if (z) {
            vg6Var.u0(this.b0);
            this.b0 = false;
            return;
        }
        vg6Var.V0(true);
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg6.r(android.view.View, int, int, int[], int):void");
    }

    @Override
    public final void onStopNestedScroll(View view) {
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
