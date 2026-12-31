package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class v5f extends l86 {
    public boolean I;
    public final l6f J;

    public v5f(l6f l6fVar) {
        this.J = l6fVar;
    }

    @Override
    public final void a0(xh2 xh2Var, oc9 oc9Var) {
        boolean z = n21.a;
        try {
            super.a0(xh2Var, oc9Var);
        } catch (IndexOutOfBoundsException e) {
            qe4.g(e, true);
            pm.h3(new ocb(this, (byte) 27));
        }
    }

    @Override
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.R.getPaddingTop();
        }
        super.g1(i, i2);
    }

    @Override
    public final int n0(int r17, defpackage.xh2 r18, defpackage.oc9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v5f.n0(int, xh2, oc9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, oc9 oc9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, oc9Var, i);
            return;
        }
        n86 n86Var = new n86(recyclerView.getContext(), 0);
        n86Var.a = i;
        v0(n86Var);
    }
}
