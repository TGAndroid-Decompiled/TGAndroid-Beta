package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class si1 extends qba {
    public final qi1 i2;
    public final hba[] j2;
    public final kj1 k2;

    public si1(kj1 kj1Var, kj1 kj1Var2, Activity activity, Integer num, int i, ule uleVar, int i2, int i3, qi1 qi1Var, hba[] hbaVarArr) {
        super(kj1Var2, activity, true, num, i, true, uleVar, i2, i3);
        this.k2 = kj1Var;
        this.i2 = qi1Var;
        this.j2 = hbaVarArr;
    }

    @Override
    public final long getDialogId() {
        return this.k2.a;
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
        this.i2.a(Long.valueOf(longValue), num, tL_starGiftUnique);
        hba hbaVar = this.j2[0];
        if (hbaVar != null) {
            this.k2.U = null;
            hbaVar.dismiss();
        }
    }
}
