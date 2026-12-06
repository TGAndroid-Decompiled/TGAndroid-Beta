package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class js8 extends r8a {
    public final ff7 f2;
    public final h8a[] g2;
    public final PremiumPreviewFragment h2;

    public js8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, nvb nvbVar, int i2, ff7 ff7Var, h8a[] h8aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, nvbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = ff7Var;
        this.g2 = h8aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        h8a h8aVar = this.g2[0];
        if (h8aVar != null) {
            this.h2.v0 = null;
            h8aVar.dismiss();
        }
    }
}
