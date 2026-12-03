package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class tq8 extends y6a {
    public final ne7 f2;
    public final o6a[] g2;
    public final PremiumPreviewFragment h2;

    public tq8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, stb stbVar, int i2, ne7 ne7Var, o6a[] o6aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, stbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = ne7Var;
        this.g2 = o6aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        o6a o6aVar = this.g2[0];
        if (o6aVar != null) {
            this.h2.v0 = null;
            o6aVar.dismiss();
        }
    }
}
