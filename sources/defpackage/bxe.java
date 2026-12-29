package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class bxe extends xb6 {
    public boolean I;
    public final xxe J;

    public bxe(xxe xxeVar) {
        this.J = xxeVar;
    }

    @Override
    public final void a0(jj2 jj2Var, zh9 zh9Var) {
        boolean z = z21.a;
        try {
            super.a0(jj2Var, zh9Var);
        } catch (IndexOutOfBoundsException e) {
            ug4.g(e, true);
            nm.h3(new axe(this, (byte) 0));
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
    public final int n0(int r17, defpackage.jj2 r18, defpackage.zh9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bxe.n0(int, jj2, zh9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, zh9 zh9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, zh9Var, i);
            return;
        }
        zb6 zb6Var = new zb6(recyclerView.getContext(), 0);
        zb6Var.a = i;
        v0(zb6Var);
    }
}
