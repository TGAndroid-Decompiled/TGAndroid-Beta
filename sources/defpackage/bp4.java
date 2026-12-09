package defpackage;

import java.util.ArrayList;
public final class bp4 implements bv3 {
    public final ArrayList a;
    public final v53 b;

    public bp4(v53 v53Var, ArrayList arrayList) {
        this.b = v53Var;
        this.a = arrayList;
    }

    @Override
    public final void a(fya fyaVar, boolean z, float f, float f2) {
        ArrayList arrayList = fyaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(fyaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
