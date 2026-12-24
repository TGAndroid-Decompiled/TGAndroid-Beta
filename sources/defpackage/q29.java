package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class q29 extends xja {
    public final nn7 i2;
    public final oja[] j2;
    public final PremiumPreviewFragment k2;

    public q29(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, h8c h8cVar, int i2, nn7 nn7Var, oja[] ojaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, h8cVar, i2);
        this.k2 = premiumPreviewFragment;
        this.i2 = nn7Var;
        this.j2 = ojaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(l, num);
        oja ojaVar = this.j2[0];
        if (ojaVar != null) {
            this.k2.y0 = null;
            ojaVar.dismiss();
        }
    }
}
