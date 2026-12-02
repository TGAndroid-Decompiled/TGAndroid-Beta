package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class lt0 implements ta4, jqa, lqa, md, oic {
    public final yt0 a;

    public lt0(yt0 yt0Var) {
        this.a = yt0Var;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.a.y0();
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return nqa.j(recyclerView);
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
        this.a.v0((cec) obj);
    }

    @Override
    public final RecyclerView i(View view) {
        yt0 yt0Var = this.a;
        if (yt0Var.a) {
            return ((xt0) view).c;
        }
        yt0Var.L.getClass();
        return ((c5b) view).a;
    }

    @Override
    public final void n(pd pdVar, int i) {
        yt0 yt0Var = this.a;
        yt0Var.getClass();
        yt0Var.presentFragment(new pdc(6, null));
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        dn9.d(recyclerView);
    }

    @Override
    public final void G(float f, int i) {
    }
}
