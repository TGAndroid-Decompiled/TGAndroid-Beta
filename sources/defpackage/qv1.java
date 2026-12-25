package defpackage;

import java.util.ArrayList;
public final class qv1 extends ws8 {
    public final ArrayList a;
    public final boolean[] b;
    public final wx1 c;

    public qv1(wx1 wx1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = wx1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Kb(i2, arrayList, z, z2);
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final vz5 k(int i) {
        return null;
    }

    @Override
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override
    public final int D(int i, bzc bzcVar) {
        return i;
    }
}
