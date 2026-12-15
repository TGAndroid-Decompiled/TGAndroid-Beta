package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class eu8 extends jaa {
    public final yg7 f2;
    public final y9a[] g2;
    public final PremiumPreviewFragment h2;

    public eu8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, rxb rxbVar, int i2, yg7 yg7Var, y9a[] y9aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, rxbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = yg7Var;
        this.g2 = y9aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        y9a y9aVar = this.g2[0];
        if (y9aVar != null) {
            this.h2.v0 = null;
            y9aVar.dismiss();
        }
    }
}
