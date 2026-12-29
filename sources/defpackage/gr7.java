package defpackage;

import android.content.Context;
import android.view.View;
public final class gr7 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        hr7 hr7Var = (hr7) view;
        hr7Var.a(v6fVar.d, v6fVar.A, (fib) v6fVar.H);
        hr7Var.b(v6fVar.e, false);
        boolean z2 = v6fVar.f;
        if (hr7Var.h != z2) {
            hr7Var.h = z2;
            hr7Var.J.a(z2);
            hr7Var.invalidate();
        }
        hr7Var.setOnCheckboxClick(v6fVar.E);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new hr7(context, uleVar);
    }
}
