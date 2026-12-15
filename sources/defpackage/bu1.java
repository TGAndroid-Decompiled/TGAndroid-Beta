package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class bu1 extends rl8 {
    public final Bitmap a;
    public final ArrayList b;
    public final gw1 c;

    public bu1(gw1 gw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = gw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        this.c.I((tu6) this.b.get(0), xocVar, z, i2, z2, 0L);
    }

    @Override
    public final vt5 k(int i) {
        return new vt5(this.a, null, 0);
    }
}
