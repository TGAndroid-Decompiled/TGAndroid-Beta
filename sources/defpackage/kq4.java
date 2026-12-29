package defpackage;

import java.util.ArrayList;
public final class kq4 implements fw3 {
    public final ArrayList a;
    public final k53 b;

    public kq4(k53 k53Var, ArrayList arrayList) {
        this.b = k53Var;
        this.a = arrayList;
    }

    @Override
    public final void a(sza szaVar, boolean z, float f, float f2) {
        ArrayList arrayList = szaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(szaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
