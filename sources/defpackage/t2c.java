package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class t2c extends e76 {
    public boolean I;
    public final r3c J;

    public t2c(r3c r3cVar) {
        this.J = r3cVar;
    }

    @Override
    public final void a0(xh2 xh2Var, rb9 rb9Var) {
        boolean z = g11.a;
        try {
            super.a0(xh2Var, rb9Var);
        } catch (IndexOutOfBoundsException e) {
            ed4.g(e, true);
            hl.d3(new y1c(this, (byte) 1));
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
    public final int n0(int r17, defpackage.xh2 r18, defpackage.rb9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t2c.n0(int, xh2, rb9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, rb9 rb9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, rb9Var, i);
            return;
        }
        g76 g76Var = new g76(recyclerView.getContext(), 0);
        g76Var.a = i;
        v0(g76Var);
    }
}
