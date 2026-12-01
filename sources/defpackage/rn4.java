package defpackage;

import java.util.ArrayList;
public final class rn4 implements yt3 {
    public final ArrayList a;
    public final s43 b;

    public rn4(s43 s43Var, ArrayList arrayList) {
        this.b = s43Var;
        this.a = arrayList;
    }

    @Override
    public final void a(tua tuaVar, boolean z, float f, float f2) {
        ArrayList arrayList = tuaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(tuaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
