package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class t4c extends u86 {
    public boolean I;
    public final q5c J;

    public t4c(q5c q5cVar) {
        this.J = q5cVar;
    }

    @Override
    public final void a0(dj2 dj2Var, ld9 ld9Var) {
        boolean z = d21.a;
        try {
            super.a0(dj2Var, ld9Var);
        } catch (IndexOutOfBoundsException e) {
            ue4.g(e, true);
            ol.d3(new cyb(this, (byte) 3));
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
    public final int n0(int r17, defpackage.dj2 r18, defpackage.ld9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t4c.n0(int, dj2, ld9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, ld9Var, i);
            return;
        }
        w86 w86Var = new w86(recyclerView.getContext(), 0);
        w86Var.a = i;
        v0(w86Var);
    }
}
