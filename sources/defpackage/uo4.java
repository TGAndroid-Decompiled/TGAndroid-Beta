package defpackage;

import java.util.ArrayList;
public final class uo4 implements tu3 {
    public final ArrayList a;
    public final l53 b;

    public uo4(l53 l53Var, ArrayList arrayList) {
        this.b = l53Var;
        this.a = arrayList;
    }

    @Override
    public final void a(axa axaVar, boolean z, float f, float f2) {
        ArrayList arrayList = axaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(axaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
