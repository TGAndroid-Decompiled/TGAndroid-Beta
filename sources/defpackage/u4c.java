package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class u4c extends v86 {
    public boolean I;
    public final r5c J;

    public u4c(r5c r5cVar) {
        this.J = r5cVar;
    }

    @Override
    public final void a0(dj2 dj2Var, md9 md9Var) {
        boolean z = d21.a;
        try {
            super.a0(dj2Var, md9Var);
        } catch (IndexOutOfBoundsException e) {
            ve4.g(e, true);
            ol.d3(new dyb(this, (byte) 3));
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
    public final int n0(int r17, defpackage.dj2 r18, defpackage.md9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u4c.n0(int, dj2, md9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, md9Var, i);
            return;
        }
        x86 x86Var = new x86(recyclerView.getContext(), 0);
        x86Var.a = i;
        v0(x86Var);
    }
}
