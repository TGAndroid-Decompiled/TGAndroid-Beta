package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class pi1 extends m9a {
    public final ki1 f2;
    public final c9a[] g2;
    public final hj1 h2;

    public pi1(hj1 hj1Var, hj1 hj1Var2, Activity activity, Integer num, int i, iwb iwbVar, int i2, int i3, ki1 ki1Var, c9a[] c9aVarArr) {
        super(hj1Var2, activity, true, num, i, true, iwbVar, i2, i3);
        this.h2 = hj1Var;
        this.f2 = ki1Var;
        this.g2 = c9aVarArr;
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
        c9a c9aVar = this.g2[0];
        if (c9aVar != null) {
            this.h2.R = null;
            c9aVar.dismiss();
        }
    }
}
