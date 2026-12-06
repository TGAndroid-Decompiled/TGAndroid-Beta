package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class li1 extends r8a {
    public final gi1 f2;
    public final h8a[] g2;
    public final dj1 h2;

    public li1(dj1 dj1Var, dj1 dj1Var2, Activity activity, Integer num, int i, nvb nvbVar, int i2, int i3, gi1 gi1Var, h8a[] h8aVarArr) {
        super(dj1Var2, activity, true, num, i, true, nvbVar, i2, i3);
        this.h2 = dj1Var;
        this.f2 = gi1Var;
        this.g2 = h8aVarArr;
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
        h8a h8aVar = this.g2[0];
        if (h8aVar != null) {
            this.h2.R = null;
            h8aVar.dismiss();
        }
    }
}
