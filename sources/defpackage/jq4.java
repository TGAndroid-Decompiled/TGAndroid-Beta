package defpackage;

import java.util.ArrayList;
public final class jq4 implements ew3 {
    public final ArrayList a;
    public final j53 b;

    public jq4(j53 j53Var, ArrayList arrayList) {
        this.b = j53Var;
        this.a = arrayList;
    }

    @Override
    public final void a(xxa xxaVar, boolean z, float f, float f2) {
        ArrayList arrayList = xxaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(xxaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
