package defpackage;

import java.util.ArrayList;
public final class op4 implements rv3 {
    public final ArrayList a;
    public final c63 b;

    public op4(c63 c63Var, ArrayList arrayList) {
        this.b = c63Var;
        this.a = arrayList;
    }

    @Override
    public final void a(l1b l1bVar, boolean z, float f, float f2) {
        ArrayList arrayList = l1bVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(l1bVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
