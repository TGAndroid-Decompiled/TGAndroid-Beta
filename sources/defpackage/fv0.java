package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class fv0 implements ag4, g3b, i3b, ve, ohe {
    public final rv0 a;

    public fv0(rv0 rv0Var) {
        this.a = rv0Var;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        this.a.G0();
    }

    @Override
    public final int b() {
        return this.a.n;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return k3b.j(recyclerView);
    }

    @Override
    public final RecyclerView i(View view) {
        rv0 rv0Var = this.a;
        if (rv0Var.a) {
            return ((qv0) view).c;
        }
        rv0Var.O.getClass();
        return ((tib) view).a;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.D0((lce) obj);
    }

    @Override
    public final void n(RecyclerView recyclerView) {
        de9.a(recyclerView);
    }

    @Override
    public final void o(df dfVar, int i) {
        rv0 rv0Var = this.a;
        rv0Var.getClass();
        rv0Var.presentFragment(new ybe(6, null));
    }

    @Override
    public final void e0(float f, int i) {
    }
}
