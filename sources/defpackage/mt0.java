package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class mt0 implements sa4, pra, rra, nd, dkc {
    public final zt0 a;

    public mt0(zt0 zt0Var) {
        this.a = zt0Var;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        this.a.y0();
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return tra.j(recyclerView);
    }

    @Override
    public final int c() {
        return this.a.n;
    }

    @Override
    public final RecyclerView h(View view) {
        zt0 zt0Var = this.a;
        if (zt0Var.a) {
            return ((yt0) view).c;
        }
        zt0Var.L.getClass();
        return ((q6b) view).a;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.v0((rfc) obj);
    }

    @Override
    public final void n(qd qdVar, int i) {
        zt0 zt0Var = this.a;
        zt0Var.getClass();
        zt0Var.presentFragment(new efc(6, null));
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        io9.d(recyclerView);
    }

    @Override
    public final void J(float f, int i) {
    }
}
