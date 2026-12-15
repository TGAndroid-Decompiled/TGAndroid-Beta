package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class qi1 extends naa {
    public final li1 f2;
    public final caa[] g2;
    public final ij1 h2;

    public qi1(ij1 ij1Var, ij1 ij1Var2, Activity activity, Integer num, int i, ayb aybVar, int i2, int i3, li1 li1Var, caa[] caaVarArr) {
        super(ij1Var2, activity, true, num, i, true, aybVar, i2, i3);
        this.h2 = ij1Var;
        this.f2 = li1Var;
        this.g2 = caaVarArr;
    }

    @Override
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        if (l == null) {
            longValue = 0;
        } else {
            longValue = l.longValue();
        }
        this.f2.a(Long.valueOf(longValue), num, tL_starGiftUnique);
        caa caaVar = this.g2[0];
        if (caaVar != null) {
            this.h2.R = null;
            caaVar.dismiss();
        }
    }
}
