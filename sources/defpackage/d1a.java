package defpackage;

import android.content.Context;
import android.view.View;
public final class d1a extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        e1a e1aVar = (e1a) view;
        e1aVar.set((r7c) lceVar.H);
        e1aVar.setTranslationLoading(lceVar.e);
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        if (lceVar.d == lceVar2.d && lceVar.H == lceVar2.H && lceVar.e == lceVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        e1a e1aVar = new e1a(i, krdVar, context);
        e1aVar.setPadding(an.M(20.0f), 0, an.M(20.0f), an.M(16.0f));
        return e1aVar;
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.d == lceVar2.d) {
            return true;
        }
        return false;
    }
}
