package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class tu1 extends js8 {
    public final Bitmap a;
    public final ArrayList b;
    public final zw1 c;

    public tu1(zw1 zw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = zw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        this.c.K((p07) this.b.get(0), bycVar, z, i2, z2, 0L);
    }

    @Override
    public final sy5 k(int i) {
        return new sy5(this.a, null, 0);
    }
}
