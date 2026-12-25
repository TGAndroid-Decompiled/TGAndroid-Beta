package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class kic extends bi6 {
    public boolean I;
    public final gjc J;

    public kic(gjc gjcVar) {
        this.J = gjcVar;
    }

    @Override
    public final void a0(cm2 cm2Var, so9 so9Var) {
        boolean z = e41.a;
        try {
            super.a0(cm2Var, so9Var);
        } catch (IndexOutOfBoundsException e) {
            rk4.g(e, true);
            cn.g3(new tsb(this, (byte) 27));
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
            i2 -= this.J.R.getPaddingTop();
        }
        super.g1(i, i2);
    }

    @Override
    public final int n0(int r17, defpackage.cm2 r18, defpackage.so9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kic.n0(int, cm2, so9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, so9Var, i);
            return;
        }
        di6 di6Var = new di6(recyclerView.getContext(), 0);
        di6Var.a = i;
        v0(di6Var);
    }
}
