package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ni1 extends jca {
    public final ii1 f2;
    public final zba[] g2;
    public final fj1 h2;

    public ni1(fj1 fj1Var, fj1 fj1Var2, Activity activity, Integer num, int i, k0c k0cVar, int i2, int i3, ii1 ii1Var, zba[] zbaVarArr) {
        super(fj1Var2, activity, true, num, i, true, k0cVar, i2, i3);
        this.h2 = fj1Var;
        this.f2 = ii1Var;
        this.g2 = zbaVarArr;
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
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        if (l == null) {
            longValue = 0;
        } else {
            longValue = l.longValue();
        }
        this.f2.a(Long.valueOf(longValue), num, tL_starGiftUnique);
        zba zbaVar = this.g2[0];
        if (zbaVar != null) {
            this.h2.R = null;
            zbaVar.dismiss();
        }
    }
}
