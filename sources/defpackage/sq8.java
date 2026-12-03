package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class sq8 extends x6a {
    public final le7 f2;
    public final n6a[] g2;
    public final PremiumPreviewFragment h2;

    public sq8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, rtb rtbVar, int i2, le7 le7Var, n6a[] n6aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, rtbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = le7Var;
        this.g2 = n6aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        n6a n6aVar = this.g2[0];
        if (n6aVar != null) {
            this.h2.v0 = null;
            n6aVar.dismiss();
        }
    }
}
