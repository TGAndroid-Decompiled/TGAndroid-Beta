package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class kj1 extends iia {
    public final fj1 i2;
    public final zha[] j2;
    public final ck1 k2;

    public kj1(ck1 ck1Var, ck1 ck1Var2, Activity activity, Integer num, int i, f6c f6cVar, int i2, int i3, fj1 fj1Var, zha[] zhaVarArr) {
        super(ck1Var2, activity, true, num, i, true, f6cVar, i2, i3);
        this.k2 = ck1Var;
        this.i2 = fj1Var;
        this.j2 = zhaVarArr;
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
        zha zhaVar = this.j2[0];
        if (zhaVar != null) {
            this.k2.U = null;
            zhaVar.dismiss();
        }
    }
}
