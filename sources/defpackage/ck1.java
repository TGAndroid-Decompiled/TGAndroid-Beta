package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ck1 extends pja {
    public final xj1 i2;
    public final gja[] j2;
    public final uk1 k2;

    public ck1(uk1 uk1Var, uk1 uk1Var2, Activity activity, Integer num, int i, krd krdVar, int i2, int i3, xj1 xj1Var, gja[] gjaVarArr) {
        super(uk1Var2, activity, true, num, i, true, krdVar, i2, i3);
        this.k2 = uk1Var;
        this.i2 = xj1Var;
        this.j2 = gjaVarArr;
    }

    @Override
    public final long getDialogId() {
        return this.k2.a;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        if (l == null) {
            longValue = 0;
        } else {
            longValue = l.longValue();
        }
        this.i2.a(Long.valueOf(longValue), num, tL_starGiftUnique);
        gja gjaVar = this.j2[0];
        if (gjaVar != null) {
            this.k2.U = null;
            gjaVar.dismiss();
        }
    }
}
