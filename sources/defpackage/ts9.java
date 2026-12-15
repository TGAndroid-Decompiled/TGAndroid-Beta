package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class ts9 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        us9 us9Var = (us9) view;
        us9Var.set((TL_iv.RichMessage) gicVar.H);
        us9Var.setTranslationLoading(gicVar.e);
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        if (gicVar.d == gicVar2.d && gicVar.H == gicVar2.H && gicVar.e == gicVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        us9 us9Var = new us9(i, yxbVar, context);
        us9Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        return us9Var;
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.d == gicVar2.d) {
            return true;
        }
        return false;
    }
}
