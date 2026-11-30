package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class ns0 implements b94, ena, gna, ed, efc {
    public final at0 a;

    public ns0(at0 at0Var) {
        this.a = at0Var;
    }

    @Override
    public final int b() {
        return this.a.n;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return ina.j(recyclerView);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.t0((tac) obj);
    }

    @Override
    public final RecyclerView j(View view) {
        at0 at0Var = this.a;
        if (at0Var.a) {
            return ((zs0) view).c;
        }
        at0Var.L.getClass();
        return ((y1b) view).a;
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        ck9.d(recyclerView);
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        this.a.x0();
    }

    @Override
    public final void w(hd hdVar, int i) {
        at0 at0Var = this.a;
        at0Var.getClass();
        at0Var.presentFragment(new gac(6, null));
    }

    @Override
    public final void v0(float f, int i) {
    }
}
