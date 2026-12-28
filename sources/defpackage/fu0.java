package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class fu0 implements kc4, isa, ksa, re, b8f {
    public final ru0 a;

    public fu0(ru0 ru0Var) {
        this.a = ru0Var;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        this.a.G0();
    }

    @Override
    public final int b() {
        return this.a.n;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return msa.j(recyclerView);
    }

    @Override
    public final RecyclerView i(View view) {
        ru0 ru0Var = this.a;
        if (ru0Var.a) {
            return ((qu0) view).c;
        }
        ru0Var.O.getClass();
        return ((p7b) view).a;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.D0((d3f) obj);
    }

    @Override
    public final void n(RecyclerView recyclerView) {
        g59.a(recyclerView);
    }

    @Override
    public final void u(ze zeVar, int i) {
        ru0 ru0Var = this.a;
        ru0Var.getClass();
        ru0Var.presentFragment(new q2f(6, null));
    }

    @Override
    public final void a0(float f, int i) {
    }
}
