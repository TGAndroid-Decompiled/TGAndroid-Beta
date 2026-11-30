package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class ns0 implements d94, loa, noa, fd, lgc {
    public final at0 a;

    public ns0(at0 at0Var) {
        this.a = at0Var;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        this.a.x0();
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return poa.j(recyclerView);
    }

    @Override
    public final int c() {
        return this.a.n;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.u0((acc) obj);
    }

    @Override
    public final RecyclerView i(View view) {
        at0 at0Var = this.a;
        if (at0Var.a) {
            return ((zs0) view).c;
        }
        at0Var.L.getClass();
        return ((e3b) view).a;
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        jl9.d(recyclerView);
    }

    @Override
    public final void u(id idVar, int i) {
        at0 at0Var = this.a;
        at0Var.getClass();
        at0Var.presentFragment(new nbc(6, null));
    }

    @Override
    public final void X(float f, int i) {
    }
}
