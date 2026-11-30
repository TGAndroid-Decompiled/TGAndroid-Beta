package defpackage;

import java.util.ArrayList;
public final class um4 implements dt3 {
    public final ArrayList a;
    public final x33 b;

    public um4(x33 x33Var, ArrayList arrayList) {
        this.b = x33Var;
        this.a = arrayList;
    }

    @Override
    public final void a(pta ptaVar, boolean z, float f, float f2) {
        ArrayList arrayList = ptaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(ptaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
