package defpackage;

import android.content.Context;
import android.view.View;
public final class sua extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        Object obj = lceVar.H;
        if (obj instanceof l99) {
            l99 l99Var = (l99) obj;
            ((uua) view).b(lceVar.m, l99Var.d, l99Var.e, z);
        } else if (obj instanceof xp7) {
            ((uua) view).a(lceVar.m, ((xp7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new uua(context);
    }
}
