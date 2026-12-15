package defpackage;

import java.util.ArrayList;
public final class qp4 implements qv3 {
    public final ArrayList a;
    public final h63 b;

    public qp4(h63 h63Var, ArrayList arrayList) {
        this.b = h63Var;
        this.a = arrayList;
    }

    @Override
    public final void a(nza nzaVar, boolean z, float f, float f2) {
        ArrayList arrayList = nzaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(nzaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
