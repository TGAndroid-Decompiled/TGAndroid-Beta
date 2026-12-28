package defpackage;

import android.content.Context;
import android.view.View;
public final class ct0 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        dt0 dt0Var = (dt0) view;
        a0f a0fVar = (a0f) d3fVar.H;
        dt0Var.a.setText(a0fVar.b);
        dt0Var.b.setText(a0fVar.c);
        if (dt0Var.c != z) {
            dt0Var.invalidate();
        }
        dt0Var.c = z;
        dt0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new dt0(context);
    }
}
