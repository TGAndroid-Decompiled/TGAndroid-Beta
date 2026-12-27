package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class kv1 extends st8 {
    public final Bitmap a;
    public final ArrayList b;
    public final rx1 c;

    public kv1(rx1 rx1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = rx1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        this.c.K((t17) this.b.get(0), sjeVar, z, i2, z2, 0L);
    }

    @Override
    public final qz5 k(int i) {
        return new qz5(this.a, null, 0);
    }
}
