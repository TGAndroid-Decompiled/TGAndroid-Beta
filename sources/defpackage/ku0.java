package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class ku0 implements df4, a2b, c2b, wd, wvc {
    public final xu0 a;

    public ku0(xu0 xu0Var) {
        this.a = xu0Var;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        this.a.G0();
    }

    @Override
    public final int b() {
        return this.a.n;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return e2b.j(recyclerView);
    }

    @Override
    public final RecyclerView j(View view) {
        xu0 xu0Var = this.a;
        if (xu0Var.a) {
            return ((wu0) view).c;
        }
        xu0Var.O.getClass();
        return ((chb) view).a;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.D0((zqc) obj);
    }

    @Override
    public final void p(ee eeVar, int i) {
        xu0 xu0Var = this.a;
        xu0Var.getClass();
        xu0Var.presentFragment(new mqc(6, null));
    }

    @Override
    public final void s(RecyclerView recyclerView) {
        le9.b(recyclerView);
    }

    @Override
    public final void z0(float f, int i) {
    }
}
