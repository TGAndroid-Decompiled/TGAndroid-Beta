package defpackage;

import java.util.ArrayList;
public final class td5 extends zth {
    public final ArrayList a;
    public final ArrayList b;
    public final wd5 c;

    public td5(wd5 wd5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = wd5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override
    public final boolean b(int i, int i2) {
        xyb xybVar;
        xyb xybVar2;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        wd5 wd5Var = this.c;
        if (i < size && i2 < wd5Var.e.size()) {
            return ((fd2) arrayList.get(i)).equals(wd5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = wd5Var.e;
        ArrayList arrayList3 = wd5Var.e;
        ArrayList arrayList4 = wd5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 >= 0 && size3 < arrayList4.size() && size2 >= 0 && size2 < arrayList5.size()) {
            if (z77.G1(((xyb) arrayList5.get(size2)).peer) == z77.G1(((xyb) arrayList4.get(size3)).peer)) {
                return true;
            }
            return false;
        }
        if (i < arrayList.size()) {
            xybVar = ((fd2) arrayList.get(i)).a;
        } else {
            xybVar = (xyb) arrayList5.get(size2);
        }
        if (i2 < arrayList3.size()) {
            xybVar2 = ((fd2) arrayList3.get(i2)).a;
        } else {
            xybVar2 = (xyb) arrayList4.get(size3);
        }
        if (z77.G1(xybVar.peer) == z77.G1(xybVar2.peer)) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        wd5 wd5Var = this.c;
        return wd5Var.f.size() + wd5Var.e.size();
    }

    @Override
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
