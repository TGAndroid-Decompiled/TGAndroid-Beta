package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class d9c extends nb6 {
    public boolean I;
    public final z9c J;

    public d9c(z9c z9cVar) {
        this.J = z9cVar;
    }

    @Override
    public final void a0(yj2 yj2Var, bh9 bh9Var) {
        boolean z = o21.a;
        try {
            super.a0(yj2Var, bh9Var);
        } catch (IndexOutOfBoundsException e) {
            bg4.g(e, true);
            bm.f3(new cub(this, (byte) 16));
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
    public final int n0(int r17, defpackage.yj2 r18, defpackage.bh9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d9c.n0(int, yj2, bh9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, bh9 bh9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, bh9Var, i);
            return;
        }
        pb6 pb6Var = new pb6(recyclerView.getContext(), 0);
        pb6Var.a = i;
        v0(pb6Var);
    }
}
