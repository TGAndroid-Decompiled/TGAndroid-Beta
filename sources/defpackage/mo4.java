package defpackage;

import java.util.ArrayList;
public final class mo4 implements su3 {
    public final ArrayList a;
    public final m53 b;

    public mo4(m53 m53Var, ArrayList arrayList) {
        this.b = m53Var;
        this.a = arrayList;
    }

    @Override
    public final void a(nva nvaVar, boolean z, float f, float f2) {
        ArrayList arrayList = nvaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(nvaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
