package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class j7c extends ra6 {
    public boolean I;
    public final f8c J;

    public j7c(f8c f8cVar) {
        this.J = f8cVar;
    }

    @Override
    public final void a0(mj2 mj2Var, fg9 fg9Var) {
        boolean z = o21.a;
        try {
            super.a0(mj2Var, fg9Var);
        } catch (IndexOutOfBoundsException e) {
            mf4.g(e, true);
            bm.f3(new psb(this, (byte) 15));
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
    public final int n0(int r17, defpackage.mj2 r18, defpackage.fg9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j7c.n0(int, mj2, fg9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, fg9 fg9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, fg9Var, i);
            return;
        }
        ta6 ta6Var = new ta6(recyclerView.getContext(), 0);
        ta6Var.a = i;
        v0(ta6Var);
    }
}
