package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class hu8 extends maa {
    public final bh7 f2;
    public final baa[] g2;
    public final PremiumPreviewFragment h2;

    public hu8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, yxb yxbVar, int i2, bh7 bh7Var, baa[] baaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, yxbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = bh7Var;
        this.g2 = baaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        baa baaVar = this.g2[0];
        if (baaVar != null) {
            this.h2.v0 = null;
            baaVar.dismiss();
        }
    }
}
