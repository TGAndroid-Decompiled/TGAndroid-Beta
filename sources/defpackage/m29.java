package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class m29 extends pja {
    public final en7 i2;
    public final gja[] j2;
    public final PremiumPreviewFragment k2;

    public m29(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, krd krdVar, int i2, en7 en7Var, gja[] gjaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, krdVar, i2);
        this.k2 = premiumPreviewFragment;
        this.i2 = en7Var;
        this.j2 = gjaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(l, num);
        gja gjaVar = this.j2[0];
        if (gjaVar != null) {
            this.k2.y0 = null;
            gjaVar.dismiss();
        }
    }
}
