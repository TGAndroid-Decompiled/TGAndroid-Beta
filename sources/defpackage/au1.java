package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class au1 extends qj8 {
    public final Bitmap a;
    public final ArrayList b;
    public final gw1 c;

    public au1(gw1 gw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = gw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.H((ct6) this.b.get(0), lmcVar, z, i2, z2, 0L);
    }

    @Override
    public final vr5 k(int i) {
        return new vr5(this.a, null, 0);
    }
}
