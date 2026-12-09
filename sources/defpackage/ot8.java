package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class ot8 extends m9a {
    public final lg7 f2;
    public final c9a[] g2;
    public final PremiumPreviewFragment h2;

    public ot8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, iwb iwbVar, int i2, lg7 lg7Var, c9a[] c9aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, iwbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = lg7Var;
        this.g2 = c9aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        c9a c9aVar = this.g2[0];
        if (c9aVar != null) {
            this.h2.v0 = null;
            c9aVar.dismiss();
        }
    }
}
