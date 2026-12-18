package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class d19 extends iia {
    public final tm7 i2;
    public final zha[] j2;
    public final PremiumPreviewFragment k2;

    public d19(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, f6c f6cVar, int i2, tm7 tm7Var, zha[] zhaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, f6cVar, i2);
        this.k2 = premiumPreviewFragment;
        this.i2 = tm7Var;
        this.j2 = zhaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(l, num);
        zha zhaVar = this.j2[0];
        if (zhaVar != null) {
            this.k2.y0 = null;
            zhaVar.dismiss();
        }
    }
}
