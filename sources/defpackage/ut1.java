package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class ut1 extends kn8 {
    public final Bitmap a;
    public final ArrayList b;
    public final zv1 c;

    public ut1(zv1 zv1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = zv1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        this.c.G((xv6) this.b.get(0), fscVar, z, i2, z2, 0L);
    }

    @Override
    public final iu5 k(int i) {
        return new iu5(this.a, null, 0);
    }
}
