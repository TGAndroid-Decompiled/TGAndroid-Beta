package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ri1 extends v9a {
    public final pi1 i2;
    public final m9a[] j2;
    public final jj1 k2;

    public ri1(jj1 jj1Var, jj1 jj1Var2, Activity activity, Integer num, int i, wie wieVar, int i2, int i3, pi1 pi1Var, m9a[] m9aVarArr) {
        super(jj1Var2, activity, true, num, i, true, wieVar, i2, i3);
        this.k2 = jj1Var;
        this.i2 = pi1Var;
        this.j2 = m9aVarArr;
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
        m9a m9aVar = this.j2[0];
        if (m9aVar != null) {
            this.k2.U = null;
            m9aVar.dismiss();
        }
    }
}
