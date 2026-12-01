package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class it1 extends hh8 {
    public final Bitmap a;
    public final ArrayList b;
    public final ov1 c;

    public it1(ov1 ov1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = ov1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, pjc pjcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.G((rr6) this.b.get(0), pjcVar, z, i2, z2, 0L);
    }

    @Override
    public final lq5 k(int i) {
        return new lq5(this.a, null, 0);
    }
}
