package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class ot0 implements v94, nna, pna, fe, pfc {
    public final au0 a;

    public ot0(au0 au0Var) {
        this.a = au0Var;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        this.a.y0();
    }

    @Override
    public final int b() {
        return this.a.n;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return rna.j(recyclerView);
    }

    @Override
    public final RecyclerView k(View view) {
        au0 au0Var = this.a;
        if (au0Var.a) {
            return ((zt0) view).c;
        }
        au0Var.L.getClass();
        return ((e2b) view).a;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.v0((ebc) obj);
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        mk9.d(recyclerView);
    }

    @Override
    public final void v(ie ieVar, int i) {
        au0 au0Var = this.a;
        au0Var.getClass();
        au0Var.presentFragment(new rac(6, null));
    }

    @Override
    public final void X(float f, int i) {
    }
}
