package defpackage;

import android.content.Context;
import android.view.View;
public final class ln2 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        mn2 mn2Var = new mn2(context, uleVar, (byte) 0);
        mn2Var.setIsSingleCell(true);
        mn2Var.setViewType(35);
        return mn2Var;
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.d == v6fVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
