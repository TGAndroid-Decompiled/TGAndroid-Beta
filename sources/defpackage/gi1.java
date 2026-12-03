package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class gi1 extends y6a {
    public final bi1 f2;
    public final o6a[] g2;
    public final yi1 h2;

    public gi1(yi1 yi1Var, yi1 yi1Var2, Activity activity, Integer num, int i, stb stbVar, int i2, int i3, bi1 bi1Var, o6a[] o6aVarArr) {
        super(yi1Var2, activity, true, num, i, true, stbVar, i2, i3);
        this.h2 = yi1Var;
        this.f2 = bi1Var;
        this.g2 = o6aVarArr;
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
        o6a o6aVar = this.g2[0];
        if (o6aVar != null) {
            this.h2.R = null;
            o6aVar.dismiss();
        }
    }
}
