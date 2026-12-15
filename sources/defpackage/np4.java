package defpackage;

import java.util.ArrayList;
public final class np4 implements nv3 {
    public final ArrayList a;
    public final h63 b;

    public np4(h63 h63Var, ArrayList arrayList) {
        this.b = h63Var;
        this.a = arrayList;
    }

    @Override
    public final void a(jza jzaVar, boolean z, float f, float f2) {
        ArrayList arrayList = jzaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(jzaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
