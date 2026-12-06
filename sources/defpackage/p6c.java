package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class p6c extends l96 {
    public boolean I;
    public final l7c J;

    public p6c(l7c l7cVar) {
        this.J = l7cVar;
    }

    @Override
    public final void a0(ij2 ij2Var, bf9 bf9Var) {
        boolean z = j21.a;
        try {
            super.a0(ij2Var, bf9Var);
        } catch (IndexOutOfBoundsException e) {
            if4.g(e, true);
            ul.e3(new wub(this, (byte) 9));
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
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    @Override
    public final int n0(int r17, defpackage.ij2 r18, defpackage.bf9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p6c.n0(int, ij2, bf9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, bf9Var, i);
            return;
        }
        n96 n96Var = new n96(recyclerView.getContext(), 0);
        n96Var.a = i;
        v0(n96Var);
    }
}
