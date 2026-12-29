package defpackage;

import android.content.Context;
import android.view.View;
public final class kg6 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((lg6) view).set((ng6) v6fVar.H);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new lg6(context);
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.H == v6fVar2.H) {
            return true;
        }
        return false;
    }
}
