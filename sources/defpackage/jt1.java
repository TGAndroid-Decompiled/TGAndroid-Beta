package defpackage;

import java.util.ArrayList;
public final class jt1 extends hh8 {
    public final ArrayList a;
    public final boolean[] b;
    public final ov1 c;

    public jt1(ov1 ov1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = ov1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override
    public final void L(int i, pjc pjcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Bb(i2, arrayList, z, z2);
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final lq5 k(int i) {
        return null;
    }

    @Override
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override
    public final int D(int i, pjc pjcVar) {
        return i;
    }
}
