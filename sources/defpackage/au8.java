package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class au8 extends v9a {
    public final yf7 i2;
    public final m9a[] j2;
    public final PremiumPreviewFragment k2;

    public au8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, wie wieVar, int i2, yf7 yf7Var, m9a[] m9aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, wieVar, i2);
        this.k2 = premiumPreviewFragment;
        this.i2 = yf7Var;
        this.j2 = m9aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(l, num);
        m9a m9aVar = this.j2[0];
        if (m9aVar != null) {
            this.k2.y0 = null;
            m9aVar.dismiss();
        }
    }
}
