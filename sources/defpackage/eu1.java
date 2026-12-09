package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class eu1 extends xk8 {
    public final Bitmap a;
    public final ArrayList b;
    public final kw1 c;

    public eu1(kw1 kw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = kw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        this.c.I((hu6) this.b.get(0), gncVar, z, i2, z2, 0L);
    }

    @Override
    public final zs5 k(int i) {
        return new zs5(this.a, null, 0);
    }
}
