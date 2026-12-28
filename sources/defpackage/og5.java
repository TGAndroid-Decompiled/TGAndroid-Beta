package defpackage;

import java.util.ArrayList;
public final class og5 extends uhh {
    public final ArrayList a;
    public final ArrayList b;
    public final rg5 c;

    public og5(rg5 rg5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = rg5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override
    public final boolean b(int i, int i2) {
        d1c d1cVar;
        d1c d1cVar2;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        rg5 rg5Var = this.c;
        if (i < size && i2 < rg5Var.e.size()) {
            return ((oe2) arrayList.get(i)).equals(rg5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = rg5Var.e;
        ArrayList arrayList3 = rg5Var.e;
        ArrayList arrayList4 = rg5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 >= 0 && size3 < arrayList4.size() && size2 >= 0 && size2 < arrayList5.size()) {
            if (xa7.G1(((d1c) arrayList5.get(size2)).peer) == xa7.G1(((d1c) arrayList4.get(size3)).peer)) {
                return true;
            }
            return false;
        }
        if (i < arrayList.size()) {
            d1cVar = ((oe2) arrayList.get(i)).a;
        } else {
            d1cVar = (d1c) arrayList5.get(size2);
        }
        if (i2 < arrayList3.size()) {
            d1cVar2 = ((oe2) arrayList3.get(i2)).a;
        } else {
            d1cVar2 = (d1c) arrayList4.get(size3);
        }
        if (xa7.G1(d1cVar.peer) == xa7.G1(d1cVar2.peer)) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        rg5 rg5Var = this.c;
        return rg5Var.f.size() + rg5Var.e.size();
    }

    @Override
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
