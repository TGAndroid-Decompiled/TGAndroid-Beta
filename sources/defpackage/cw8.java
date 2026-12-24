package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class cw8 extends jca {
    public final ji7 f2;
    public final zba[] g2;
    public final PremiumPreviewFragment h2;

    public cw8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, k0c k0cVar, int i2, ji7 ji7Var, zba[] zbaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, k0cVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = ji7Var;
        this.g2 = zbaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        zba zbaVar = this.g2[0];
        if (zbaVar != null) {
            this.h2.v0 = null;
            zbaVar.dismiss();
        }
    }
}
