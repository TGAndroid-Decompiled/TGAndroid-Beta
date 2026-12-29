package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class tv8 extends qba {
    public final fh7 i2;
    public final hba[] j2;
    public final PremiumPreviewFragment k2;

    public tv8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, ule uleVar, int i2, fh7 fh7Var, hba[] hbaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, uleVar, i2);
        this.k2 = premiumPreviewFragment;
        this.i2 = fh7Var;
        this.j2 = hbaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(l, num);
        hba hbaVar = this.j2[0];
        if (hbaVar != null) {
            this.k2.y0 = null;
            hbaVar.dismiss();
        }
    }
}
