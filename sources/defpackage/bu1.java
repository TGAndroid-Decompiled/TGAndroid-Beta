package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class bu1 extends nk8 {
    public final Bitmap a;
    public final ArrayList b;
    public final hw1 c;

    public bu1(hw1 hw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = hw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.H((vt6) this.b.get(0), wmcVar, z, i2, z2, 0L);
    }

    @Override
    public final ys5 k(int i) {
        return new ys5(this.a, null, 0);
    }
}
