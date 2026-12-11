package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class d7c extends pa6 {
    public boolean I;
    public final z7c J;

    public d7c(z7c z7cVar) {
        this.J = z7cVar;
    }

    @Override
    public final void a0(mj2 mj2Var, wf9 wf9Var) {
        boolean z = o21.a;
        try {
            super.a0(mj2Var, wf9Var);
        } catch (IndexOutOfBoundsException e) {
            lf4.g(e, true);
            am.f3(new hub(this, (byte) 13));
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
    public final int n0(int r17, defpackage.mj2 r18, defpackage.wf9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7c.n0(int, mj2, wf9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, wf9 wf9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, wf9Var, i);
            return;
        }
        ra6 ra6Var = new ra6(recyclerView.getContext(), 0);
        ra6Var.a = i;
        v0(ra6Var);
    }
}
