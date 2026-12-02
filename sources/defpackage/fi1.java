package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class fi1 extends y6a {
    public final ai1 f2;
    public final o6a[] g2;
    public final xi1 h2;

    public fi1(xi1 xi1Var, xi1 xi1Var2, Activity activity, Integer num, int i, stb stbVar, int i2, int i3, ai1 ai1Var, o6a[] o6aVarArr) {
        super(xi1Var2, activity, true, num, i, true, stbVar, i2, i3);
        this.h2 = xi1Var;
        this.f2 = ai1Var;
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
