package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ni1 extends e9a {
    public final ii1 f2;
    public final u8a[] g2;
    public final fj1 h2;

    public ni1(fj1 fj1Var, fj1 fj1Var2, Activity activity, Integer num, int i, ewb ewbVar, int i2, int i3, ii1 ii1Var, u8a[] u8aVarArr) {
        super(fj1Var2, activity, true, num, i, true, ewbVar, i2, i3);
        this.h2 = fj1Var;
        this.f2 = ii1Var;
        this.g2 = u8aVarArr;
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
        u8a u8aVar = this.g2[0];
        if (u8aVar != null) {
            this.h2.R = null;
            u8aVar.dismiss();
        }
    }
}
