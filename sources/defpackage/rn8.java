package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class rn8 extends y3a {
    public final qb7 f2;
    public final o3a[] g2;
    public final PremiumPreviewFragment h2;

    public rn8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, kqb kqbVar, int i2, qb7 qb7Var, o3a[] o3aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, kqbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = qb7Var;
        this.g2 = o3aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        o3a o3aVar = this.g2[0];
        if (o3aVar != null) {
            this.h2.v0 = null;
            o3aVar.dismiss();
        }
    }
}
