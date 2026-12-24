package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class st0 implements nb4, xva, zva, vd, aqc {
    public final fu0 a;

    public st0(fu0 fu0Var) {
        this.a = fu0Var;
    }

    @Override
    public final int b() {
        return this.a.n;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return bwa.j(recyclerView);
    }

    @Override
    public final RecyclerView h(View view) {
        fu0 fu0Var = this.a;
        if (fu0Var.a) {
            return ((eu0) view).c;
        }
        fu0Var.L.getClass();
        return ((cbb) view).a;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.w0((ykc) obj);
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        nu9.d(recyclerView);
    }

    @Override
    public final void u(de deVar, int i) {
        fu0 fu0Var = this.a;
        fu0Var.getClass();
        fu0Var.presentFragment(new lkc(6, null));
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        this.a.z0();
    }

    @Override
    public final void o0(float f, int i) {
    }
}
