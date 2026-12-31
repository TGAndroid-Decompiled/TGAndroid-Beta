package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ci1 extends q5a {
    public final ai1 i2;
    public final h5a[] j2;
    public final ti1 k2;

    public ci1(ti1 ti1Var, ti1 ti1Var2, Activity activity, Integer num, int i, wue wueVar, int i2, int i3, ai1 ai1Var, h5a[] h5aVarArr) {
        super(ti1Var2, activity, true, num, i, true, wueVar, i2, i3);
        this.k2 = ti1Var;
        this.i2 = ai1Var;
        this.j2 = h5aVarArr;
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
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        long longValue;
        if (l == null) {
            longValue = 0;
        } else {
            longValue = l.longValue();
        }
        this.i2.a(Long.valueOf(longValue), num, nxcVar);
        h5a h5aVar = this.j2[0];
        if (h5aVar != null) {
            this.k2.U = null;
            h5aVar.dismiss();
        }
    }
}
