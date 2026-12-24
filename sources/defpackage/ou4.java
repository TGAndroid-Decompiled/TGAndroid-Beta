package defpackage;

import java.util.ArrayList;
public final class ou4 implements lz3 {
    public final ArrayList a;
    public final o83 b;

    public ou4(o83 o83Var, ArrayList arrayList) {
        this.b = o83Var;
        this.a = arrayList;
    }

    @Override
    public final void a(g9b g9bVar, boolean z, float f, float f2) {
        ArrayList arrayList = g9bVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(g9bVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
