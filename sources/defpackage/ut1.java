package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class ut1 extends if8 {
    public final Bitmap a;
    public final ArrayList b;
    public final zv1 c;

    public ut1(zv1 zv1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = zv1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.G((lq6) this.b.get(0), qhcVar, z, i2, z2, 0L);
    }

    @Override
    public final hp5 k(int i) {
        return new hp5(this.a, null, 0);
    }
}
