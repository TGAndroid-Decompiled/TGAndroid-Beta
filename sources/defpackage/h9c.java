package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class h9c extends qb6 {
    public boolean I;
    public final dac J;

    public h9c(dac dacVar) {
        this.J = dacVar;
    }

    @Override
    public final void a0(yj2 yj2Var, eh9 eh9Var) {
        boolean z = o21.a;
        try {
            super.a0(yj2Var, eh9Var);
        } catch (IndexOutOfBoundsException e) {
            cg4.g(e, true);
            bm.f3(new wrb(this, (byte) 17));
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
    public final int n0(int r17, defpackage.yj2 r18, defpackage.eh9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h9c.n0(int, yj2, eh9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, eh9 eh9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, eh9Var, i);
            return;
        }
        sb6 sb6Var = new sb6(recyclerView.getContext(), 0);
        sb6Var.a = i;
        v0(sb6Var);
    }
}
