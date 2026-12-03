package defpackage;

import java.util.ArrayList;
public final class ko4 implements ru3 {
    public final ArrayList a;
    public final l53 b;

    public ko4(l53 l53Var, ArrayList arrayList) {
        this.b = l53Var;
        this.a = arrayList;
    }

    @Override
    public final void a(mva mvaVar, boolean z, float f, float f2) {
        ArrayList arrayList = mvaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(mvaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
