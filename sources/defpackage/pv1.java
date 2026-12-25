package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class pv1 extends ws8 {
    public final Bitmap a;
    public final ArrayList b;
    public final wx1 c;

    public pv1(wx1 wx1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = wx1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.L((l17) this.b.get(0), bzcVar, z, i2, z2, 0L);
    }

    @Override
    public final vz5 k(int i) {
        return new vz5(this.a, null, 0);
    }
}
