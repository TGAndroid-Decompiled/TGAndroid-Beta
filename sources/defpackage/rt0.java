package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class rt0 implements wa4, csa, esa, td, kkc {
    public final eu0 a;

    public rt0(eu0 eu0Var) {
        this.a = eu0Var;
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return gsa.j(recyclerView);
    }

    @Override
    public final int d() {
        return this.a.n;
    }

    @Override
    public final RecyclerView g(View view) {
        eu0 eu0Var = this.a;
        if (eu0Var.a) {
            return ((du0) view).c;
        }
        eu0Var.L.getClass();
        return ((z6b) view).a;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.v0((yfc) obj);
    }

    @Override
    public final void o(RecyclerView recyclerView) {
        to9.d(recyclerView);
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        this.a.y0();
    }

    @Override
    public final void r(wd wdVar, int i) {
        eu0 eu0Var = this.a;
        eu0Var.getClass();
        eu0Var.presentFragment(new lfc(6, null));
    }

    @Override
    public final void J(float f, int i) {
    }
}
