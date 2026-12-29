package defpackage;

import java.util.ArrayList;
public final class qg5 extends klh {
    public final ArrayList a;
    public final ArrayList b;
    public final tg5 c;

    public qg5(tg5 tg5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = tg5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override
    public final boolean b(int i, int i2) {
        u3c u3cVar;
        u3c u3cVar2;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        tg5 tg5Var = this.c;
        if (i < size && i2 < tg5Var.e.size()) {
            return ((pe2) arrayList.get(i)).equals(tg5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = tg5Var.e;
        ArrayList arrayList3 = tg5Var.e;
        ArrayList arrayList4 = tg5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 >= 0 && size3 < arrayList4.size() && size2 >= 0 && size2 < arrayList5.size()) {
            if (dc7.G1(((u3c) arrayList5.get(size2)).peer) == dc7.G1(((u3c) arrayList4.get(size3)).peer)) {
                return true;
            }
            return false;
        }
        if (i < arrayList.size()) {
            u3cVar = ((pe2) arrayList.get(i)).a;
        } else {
            u3cVar = (u3c) arrayList5.get(size2);
        }
        if (i2 < arrayList3.size()) {
            u3cVar2 = ((pe2) arrayList3.get(i2)).a;
        } else {
            u3cVar2 = (u3c) arrayList4.get(size3);
        }
        if (dc7.G1(u3cVar.peer) == dc7.G1(u3cVar2.peer)) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        tg5 tg5Var = this.c;
        return tg5Var.f.size() + tg5Var.e.size();
    }

    @Override
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
