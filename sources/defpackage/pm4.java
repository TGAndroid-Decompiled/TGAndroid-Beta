package defpackage;

import java.util.ArrayList;
public final class pm4 implements zs3 {
    public final ArrayList a;
    public final v33 b;

    public pm4(v33 v33Var, ArrayList arrayList) {
        this.b = v33Var;
        this.a = arrayList;
    }

    @Override
    public final void a(hsa hsaVar, boolean z, float f, float f2) {
        ArrayList arrayList = hsaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(hsaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
