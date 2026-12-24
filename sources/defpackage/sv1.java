package defpackage;

import java.util.ArrayList;
public final class sv1 extends wt8 {
    public final ArrayList a;
    public final boolean[] b;
    public final yx1 c;

    public sv1(yx1 yx1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = yx1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Jb(i2, arrayList, z, z2);
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final zz5 k(int i) {
        return null;
    }

    @Override
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override
    public final int D(int i, n0d n0dVar) {
        return i;
    }
}
