package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class b4c extends a86 {
    public boolean I;
    public final y4c J;

    public b4c(y4c y4cVar) {
        this.J = y4cVar;
    }

    @Override
    public final void a0(qi2 qi2Var, wc9 wc9Var) {
        boolean z = r11.a;
        try {
            super.a0(qi2Var, wc9Var);
        } catch (IndexOutOfBoundsException e) {
            zd4.g(e, true);
            gl.d3(new hxb(this, (byte) 5));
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
    public final int n0(int r17, defpackage.qi2 r18, defpackage.wc9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b4c.n0(int, qi2, wc9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, wc9 wc9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, wc9Var, i);
            return;
        }
        c86 c86Var = new c86(recyclerView.getContext(), 0);
        c86Var.a = i;
        v0(c86Var);
    }
}
