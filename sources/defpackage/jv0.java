package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class jv0 implements fg4, o2b, q2b, we, axc {
    public final vv0 a;

    public jv0(vv0 vv0Var) {
        this.a = vv0Var;
    }

    @Override
    public final int b() {
        return this.a.n;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return s2b.j(recyclerView);
    }

    @Override
    public final RecyclerView h(View view) {
        vv0 vv0Var = this.a;
        if (vv0Var.a) {
            return ((uv0) view).c;
        }
        vv0Var.O.getClass();
        return ((bib) view).a;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.D0((yrc) obj);
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        hd9.a(recyclerView);
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        this.a.G0();
    }

    @Override
    public final void y(ef efVar, int i) {
        vv0 vv0Var = this.a;
        vv0Var.getClass();
        vv0Var.presentFragment(new lrc(6, null));
    }

    @Override
    public final void u0(float f, int i) {
    }
}
