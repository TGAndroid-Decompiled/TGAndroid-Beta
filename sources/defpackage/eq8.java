package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class eq8 extends i6a {
    public final td7 f2;
    public final y5a[] g2;
    public final PremiumPreviewFragment h2;

    public eq8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, atb atbVar, int i2, td7 td7Var, y5a[] y5aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, atbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = td7Var;
        this.g2 = y5aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        y5a y5aVar = this.g2[0];
        if (y5aVar != null) {
            this.h2.v0 = null;
            y5aVar.dismiss();
        }
    }
}
