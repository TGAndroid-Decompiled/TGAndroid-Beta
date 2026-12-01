package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class aq8 extends e6a {
    public final td7 f2;
    public final u5a[] g2;
    public final PremiumPreviewFragment h2;

    public aq8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, vsb vsbVar, int i2, td7 td7Var, u5a[] u5aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, vsbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = td7Var;
        this.g2 = u5aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        u5a u5aVar = this.g2[0];
        if (u5aVar != null) {
            this.h2.v0 = null;
            u5aVar.dismiss();
        }
    }
}
