package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
public final class vq8 extends q5a {
    public final cd7 i2;
    public final h5a[] j2;
    public final PremiumPreviewFragment k2;

    public vq8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, wue wueVar, int i2, cd7 cd7Var, h5a[] h5aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, wueVar, i2);
        this.k2 = premiumPreviewFragment;
        this.i2 = cd7Var;
        this.j2 = h5aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        this.i2.a(l, num);
        h5a h5aVar = this.j2[0];
        if (h5aVar != null) {
            this.k2.y0 = null;
            h5aVar.dismiss();
        }
    }
}
