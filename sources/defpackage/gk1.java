package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class gk1 extends xia {
    public final bk1 i2;
    public final oia[] j2;
    public final yk1 k2;

    public gk1(yk1 yk1Var, yk1 yk1Var2, Activity activity, Integer num, int i, z6c z6cVar, int i2, int i3, bk1 bk1Var, oia[] oiaVarArr) {
        super(yk1Var2, activity, true, num, i, true, z6cVar, i2, i3);
        this.k2 = yk1Var;
        this.i2 = bk1Var;
        this.j2 = oiaVarArr;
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
        oia oiaVar = this.j2[0];
        if (oiaVar != null) {
            this.k2.U = null;
            oiaVar.dismiss();
        }
    }
}
