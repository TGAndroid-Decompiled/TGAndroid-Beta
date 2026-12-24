package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class rv1 extends wt8 {
    public final Bitmap a;
    public final ArrayList b;
    public final yx1 c;

    public rv1(yx1 yx1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = yx1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        this.c.L((a27) this.b.get(0), n0dVar, z, i2, z2, 0L);
    }

    @Override
    public final zz5 k(int i) {
        return new zz5(this.a, null, 0);
    }
}
