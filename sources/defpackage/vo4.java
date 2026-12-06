package defpackage;

import java.util.ArrayList;
public final class vo4 implements xu3 {
    public final ArrayList a;
    public final p53 b;

    public vo4(p53 p53Var, ArrayList arrayList) {
        this.b = p53Var;
        this.a = arrayList;
    }

    @Override
    public final void a(jxa jxaVar, boolean z, float f, float f2) {
        ArrayList arrayList = jxaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(jxaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
