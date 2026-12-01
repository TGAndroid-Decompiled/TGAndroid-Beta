package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class it1 extends kh8 {
    public final Bitmap a;
    public final ArrayList b;
    public final ov1 c;

    public it1(ov1 ov1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = ov1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.G((sr6) this.b.get(0), sjcVar, z, i2, z2, 0L);
    }

    @Override
    public final mq5 k(int i) {
        return new mq5(this.a, null, 0);
    }
}
