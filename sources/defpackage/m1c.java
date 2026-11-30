package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class m1c extends a66 {
    public boolean I;
    public final k2c J;

    public m1c(k2c k2cVar) {
        this.J = k2cVar;
    }

    @Override
    public final void a0(wh2 wh2Var, ka9 ka9Var) {
        boolean z = g11.a;
        try {
            super.a0(wh2Var, ka9Var);
        } catch (IndexOutOfBoundsException e) {
            yc4.g(e, true);
            gl.d3(new l1c(this, (byte) 0));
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
    public final int n0(int r17, defpackage.wh2 r18, defpackage.ka9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m1c.n0(int, wh2, ka9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, ka9Var, i);
            return;
        }
        c66 c66Var = new c66(recyclerView.getContext(), 0);
        c66Var.a = i;
        v0(c66Var);
    }
}
