package defpackage;

import java.util.ArrayList;
public final class cu1 extends nk8 {
    public final ArrayList a;
    public final boolean[] b;
    public final hw1 c;

    public cu1(hw1 hw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = hw1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Db(i2, arrayList, z, z2);
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final ys5 k(int i) {
        return null;
    }

    @Override
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override
    public final int D(int i, wmc wmcVar) {
        return i;
    }
}
