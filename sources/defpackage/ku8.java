package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class ku8 extends paa {
    public final eh7 f2;
    public final eaa[] g2;
    public final PremiumPreviewFragment h2;

    public ku8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, cyb cybVar, int i2, eh7 eh7Var, eaa[] eaaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, cybVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = eh7Var;
        this.g2 = eaaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        eaa eaaVar = this.g2[0];
        if (eaaVar != null) {
            this.h2.v0 = null;
            eaaVar.dismiss();
        }
    }
}
