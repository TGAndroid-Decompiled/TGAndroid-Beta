package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class bu1 extends ul8 {
    public final Bitmap a;
    public final ArrayList b;
    public final gw1 c;

    public bu1(gw1 gw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = gw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.I((wu6) this.b.get(0), bpcVar, z, i2, z2, 0L);
    }

    @Override
    public final yt5 k(int i) {
        return new yt5(this.a, null, 0);
    }
}
