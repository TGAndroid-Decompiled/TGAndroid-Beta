package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class i6c extends g96 {
    public boolean I;
    public final f7c J;

    public i6c(f7c f7cVar) {
        this.J = f7cVar;
    }

    @Override
    public final void a0(dj2 dj2Var, re9 re9Var) {
        boolean z = e21.a;
        try {
            super.a0(dj2Var, re9Var);
        } catch (IndexOutOfBoundsException e) {
            ef4.g(e, true);
            pl.e3(new pub(this, (byte) 9));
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
    public final int n0(int r17, defpackage.dj2 r18, defpackage.re9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6c.n0(int, dj2, re9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, re9 re9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, re9Var, i);
            return;
        }
        i96 i96Var = new i96(recyclerView.getContext(), 0);
        i96Var.a = i;
        v0(i96Var);
    }
}
