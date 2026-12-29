package defpackage;

import android.content.Context;
import android.view.View;
public final class dma extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        Object obj = v6fVar.H;
        if (obj instanceof i29) {
            i29 i29Var = (i29) obj;
            ((fma) view).b(v6fVar.m, i29Var.d, i29Var.e, z);
        } else if (obj instanceof zj7) {
            ((fma) view).a(v6fVar.m, ((zj7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new fma(context);
    }
}
