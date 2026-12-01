package defpackage;

import java.util.ArrayList;
public final class qn4 implements xt3 {
    public final ArrayList a;
    public final s43 b;

    public qn4(s43 s43Var, ArrayList arrayList) {
        this.b = s43Var;
        this.a = arrayList;
    }

    @Override
    public final void a(qua quaVar, boolean z, float f, float f2) {
        ArrayList arrayList = quaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(quaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
