package defpackage;

import java.util.ArrayList;
public final class lo4 implements ru3 {
    public final ArrayList a;
    public final l53 b;

    public lo4(l53 l53Var, ArrayList arrayList) {
        this.b = l53Var;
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
