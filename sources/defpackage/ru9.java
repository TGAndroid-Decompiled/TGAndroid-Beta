package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class ru9 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        su9 su9Var = (su9) view;
        su9Var.set((TL_iv.RichMessage) ykcVar.H);
        su9Var.setTranslationLoading(ykcVar.e);
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.d == ykcVar2.d && ykcVar.H == ykcVar2.H && ykcVar.e == ykcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        su9 su9Var = new su9(i, k0cVar, context);
        su9Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        return su9Var;
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.d == ykcVar2.d) {
            return true;
        }
        return false;
    }
}
