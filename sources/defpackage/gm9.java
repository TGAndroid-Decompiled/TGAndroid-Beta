package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class gm9 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        hm9 hm9Var = (hm9) view;
        hm9Var.set((TL_iv.RichMessage) tacVar.H);
        hm9Var.setTranslationLoading(tacVar.e);
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        if (tacVar.d == tacVar2.d && tacVar.H == tacVar2.H && tacVar.e == tacVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        hm9 hm9Var = new hm9(i, kqbVar, context);
        hm9Var.setPadding(gl.M(20.0f), 0, gl.M(20.0f), gl.M(16.0f));
        return hm9Var;
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.d == tacVar2.d) {
            return true;
        }
        return false;
    }
}
