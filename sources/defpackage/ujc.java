package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ujc extends di6 {
    public boolean I;
    public final qkc J;

    public ujc(qkc qkcVar) {
        this.J = qkcVar;
    }

    @Override
    public final void a0(em2 em2Var, sp9 sp9Var) {
        boolean z = g41.a;
        try {
            super.a0(em2Var, sp9Var);
        } catch (IndexOutOfBoundsException e) {
            tk4.g(e, true);
            cn.g3(new vub(this, (byte) 25));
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
    public final int n0(int r17, defpackage.em2 r18, defpackage.sp9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ujc.n0(int, em2, sp9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, sp9Var, i);
            return;
        }
        fi6 fi6Var = new fi6(recyclerView.getContext(), 0);
        fi6Var.a = i;
        v0(fi6Var);
    }
}
