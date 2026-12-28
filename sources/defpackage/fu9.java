package defpackage;

import android.content.Context;
import android.view.View;
public final class fu9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ((hu9) view).d((nm0) d3fVar.H, (eu9) d3fVar.I, d3fVar.s);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        hu9 hu9Var = new hu9(context, wieVar);
        hu9Var.setBackground(new uo9(aje.u0(aje.X5, wieVar)));
        return hu9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
