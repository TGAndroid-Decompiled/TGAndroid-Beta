package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class vt1 extends bi8 {
    public final Bitmap a;
    public final ArrayList b;
    public final bw1 c;

    public vt1(bw1 bw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = bw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.I((ls6) this.b.get(0), pkcVar, z, i2, z2, 0L);
    }

    @Override
    public final gr5 k(int i) {
        return new gr5(this.a, null, 0);
    }
}
