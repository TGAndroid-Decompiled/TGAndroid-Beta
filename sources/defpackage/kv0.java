package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
public final class kv0 implements hg4, o3b, q3b, we, iyc {
    public final wv0 a;

    public kv0(wv0 wv0Var) {
        this.a = wv0Var;
    }

    @Override
    public final int b() {
        return this.a.n;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return s3b.j(recyclerView);
    }

    @Override
    public final RecyclerView h(View view) {
        wv0 wv0Var = this.a;
        if (wv0Var.a) {
            return ((vv0) view).c;
        }
        wv0Var.O.getClass();
        return ((ajb) view).a;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.D0((htc) obj);
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        dg9.a(recyclerView);
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        this.a.G0();
    }

    @Override
    public final void y(ef efVar, int i) {
        wv0 wv0Var = this.a;
        wv0Var.getClass();
        wv0Var.presentFragment(new usc(6, null));
    }

    @Override
    public final void v0(float f, int i) {
    }
}
