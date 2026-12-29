package defpackage;

import android.content.Context;
import android.view.View;
public final class ct0 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        dt0 dt0Var = (dt0) view;
        p3f p3fVar = (p3f) v6fVar.H;
        dt0Var.a.setText(p3fVar.b);
        dt0Var.b.setText(p3fVar.c);
        if (dt0Var.c != z) {
            dt0Var.invalidate();
        }
        dt0Var.c = z;
        dt0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new dt0(context);
    }
}
