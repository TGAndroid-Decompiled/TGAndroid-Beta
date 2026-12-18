package defpackage;

import java.util.ArrayList;
public final class it4 implements dy3 {
    public final ArrayList a;
    public final k73 b;

    public it4(k73 k73Var, ArrayList arrayList) {
        this.b = k73Var;
        this.a = arrayList;
    }

    @Override
    public final void a(j7b j7bVar, boolean z, float f, float f2) {
        ArrayList arrayList = j7bVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(j7bVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
