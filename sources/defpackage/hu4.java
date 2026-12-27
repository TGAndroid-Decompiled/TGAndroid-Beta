package defpackage;

import java.util.ArrayList;
public final class hu4 implements fz3 {
    public final ArrayList a;
    public final f83 b;

    public hu4(f83 f83Var, ArrayList arrayList) {
        this.b = f83Var;
        this.a = arrayList;
    }

    @Override
    public final void a(z8b z8bVar, boolean z, float f, float f2) {
        ArrayList arrayList = z8bVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(z8bVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
