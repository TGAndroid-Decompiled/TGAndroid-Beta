package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ei1 extends g4a {
    public final zh1 f2;
    public final w3a[] g2;
    public final wi1 h2;

    public ei1(wi1 wi1Var, wi1 wi1Var2, Activity activity, Integer num, int i, wqb wqbVar, int i2, int i3, zh1 zh1Var, w3a[] w3aVarArr) {
        super(wi1Var2, activity, true, num, i, true, wqbVar, i2, i3);
        this.h2 = wi1Var;
        this.f2 = zh1Var;
        this.g2 = w3aVarArr;
    }

    @Override
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        if (l == null) {
            longValue = 0;
        } else {
            longValue = l.longValue();
        }
        this.f2.a(Long.valueOf(longValue), num, tL_starGiftUnique);
        w3a w3aVar = this.g2[0];
        if (w3aVar != null) {
            this.h2.R = null;
            w3aVar.dismiss();
        }
    }
}
