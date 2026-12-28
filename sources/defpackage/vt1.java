package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class vt1 extends hl8 {
    public final Bitmap a;
    public final ArrayList b;
    public final yv1 c;

    public vt1(yv1 yv1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = yv1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        this.c.M((uu6) this.b.get(0), dafVar, z, i2, z2, 0L);
    }

    @Override
    public final au5 k(int i) {
        return new au5(this.a, null, 0);
    }
}
