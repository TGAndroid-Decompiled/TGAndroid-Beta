package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class et8 extends e9a {
    public final yf7 f2;
    public final u8a[] g2;
    public final PremiumPreviewFragment h2;

    public et8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, ewb ewbVar, int i2, yf7 yf7Var, u8a[] u8aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, ewbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = yf7Var;
        this.g2 = u8aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        u8a u8aVar = this.g2[0];
        if (u8aVar != null) {
            this.h2.v0 = null;
            u8aVar.dismiss();
        }
    }
}
