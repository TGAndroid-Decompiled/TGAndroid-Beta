package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ik1 extends xja {
    public final dk1 i2;
    public final oja[] j2;
    public final al1 k2;

    public ik1(al1 al1Var, al1 al1Var2, Activity activity, Integer num, int i, h8c h8cVar, int i2, int i3, dk1 dk1Var, oja[] ojaVarArr) {
        super(al1Var2, activity, true, num, i, true, h8cVar, i2, i3);
        this.k2 = al1Var;
        this.i2 = dk1Var;
        this.j2 = ojaVarArr;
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
        oja ojaVar = this.j2[0];
        if (ojaVar != null) {
            this.k2.U = null;
            ojaVar.dismiss();
        }
    }
}
