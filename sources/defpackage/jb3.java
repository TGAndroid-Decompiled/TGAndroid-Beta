package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class jb3 implements mh9, vd {
    public final nb3 a;

    public jb3(nb3 nb3Var) {
        this.a = nb3Var;
    }

    @Override
    public final int run() {
        nb3 nb3Var = this.a;
        ArrayList arrayList = nb3Var.k3;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (((ib3) arrayList.get(i)).a == 5) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i < 0) {
            return -1;
        }
        nb3Var.h3.g1(i, bm.M(60.0f));
        return i;
    }

    @Override
    public final void u(de deVar, int i) {
        int i2;
        int i3;
        int i4;
        nb3 nb3Var = this.a;
        qb3 qb3Var = nb3Var.w3;
        ArrayList arrayList = nb3Var.n3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            mb3[] mb3VarArr = nb3Var.o3;
            if (i5 >= mb3VarArr.length) {
                i2 = ((e) qb3Var).currentAccount;
                tdb.c(i2).l(0);
                i3 = ((e) qb3Var).currentAccount;
                tdb.c(i3).l(1);
                i4 = ((e) qb3Var).currentAccount;
                tdb.c(i4).l(2);
                nb3Var.f3 = true;
                nb3Var.K1();
                nb3Var.L1(true);
                return;
            }
            mb3 mb3Var = mb3VarArr[i5];
            if (mb3Var.c > 0) {
                arrayList.add(Integer.valueOf(mb3Var.d));
            }
            i5++;
        }
    }
}
