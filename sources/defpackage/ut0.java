package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class ut0 implements ka4, jna, mna, te, wjf {
    public final gu0 a;

    public ut0(gu0 gu0Var) {
        this.a = gu0Var;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        this.a.F0();
    }

    @Override
    public final int b() {
        return this.a.n;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return ona.j(recyclerView);
    }

    @Override
    public final RecyclerView i(View view) {
        gu0 gu0Var = this.a;
        if (gu0Var.a) {
            return ((fu0) view).c;
        }
        gu0Var.O.getClass();
        return ((k2b) view).a;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.C0((aff) obj);
    }

    @Override
    public final void q(bf bfVar, int i) {
        gu0 gu0Var = this.a;
        gu0Var.getClass();
        gu0Var.presentFragment(new nef(6, null));
    }

    @Override
    public final void t(RecyclerView recyclerView) {
        dd8.a(recyclerView);
    }

    @Override
    public final void G0(float f, int i) {
    }
}
