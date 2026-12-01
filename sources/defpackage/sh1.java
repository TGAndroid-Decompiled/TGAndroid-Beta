package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class sh1 extends h6a {
    public final nh1 f2;
    public final x5a[] g2;
    public final ki1 h2;

    public sh1(ki1 ki1Var, ki1 ki1Var2, Activity activity, Integer num, int i, ysb ysbVar, int i2, int i3, nh1 nh1Var, x5a[] x5aVarArr) {
        super(ki1Var2, activity, true, num, i, true, ysbVar, i2, i3);
        this.h2 = ki1Var;
        this.f2 = nh1Var;
        this.g2 = x5aVarArr;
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
        x5a x5aVar = this.g2[0];
        if (x5aVar != null) {
            this.h2.R = null;
            x5aVar.dismiss();
        }
    }
}
