package defpackage;

import java.util.ArrayList;
public final class mu4 implements jz3 {
    public final ArrayList a;
    public final m83 b;

    public mu4(m83 m83Var, ArrayList arrayList) {
        this.b = m83Var;
        this.a = arrayList;
    }

    @Override
    public final void a(h8b h8bVar, boolean z, float f, float f2) {
        ArrayList arrayList = h8bVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(h8bVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
