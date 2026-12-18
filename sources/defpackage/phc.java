package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class phc extends ug6 {
    public boolean I;
    public final lic J;

    public phc(lic licVar) {
        this.J = licVar;
    }

    @Override
    public final void a0(bl2 bl2Var, zn9 zn9Var) {
        boolean z = g31.a;
        try {
            super.a0(bl2Var, zn9Var);
        } catch (IndexOutOfBoundsException e) {
            pj4.g(e, true);
            cm.f3(new stb(this, (byte) 22));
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
    public final int n0(int r17, defpackage.bl2 r18, defpackage.zn9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.phc.n0(int, bl2, zn9):int");
    }

    @Override
    public final void u0(RecyclerView recyclerView, zn9 zn9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, zn9Var, i);
            return;
        }
        wg6 wg6Var = new wg6(recyclerView.getContext(), 0);
        wg6Var.a = i;
        v0(wg6Var);
    }
}
