package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class iu8 extends naa {
    public final ch7 f2;
    public final caa[] g2;
    public final PremiumPreviewFragment h2;

    public iu8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, ayb aybVar, int i2, ch7 ch7Var, caa[] caaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, aybVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = ch7Var;
        this.g2 = caaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        caa caaVar = this.g2[0];
        if (caaVar != null) {
            this.h2.v0 = null;
            caaVar.dismiss();
        }
    }
}
