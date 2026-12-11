package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ab3 implements je9, ud {
    public final eb3 a;

    public ab3(eb3 eb3Var) {
        this.a = eb3Var;
    }

    @Override
    public final void p(ce ceVar, int i) {
        int i2;
        int i3;
        int i4;
        eb3 eb3Var = this.a;
        hb3 hb3Var = eb3Var.x3;
        ArrayList arrayList = eb3Var.o3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            db3[] db3VarArr = eb3Var.p3;
            if (i5 >= db3VarArr.length) {
                i2 = ((e) hb3Var).currentAccount;
                gab.c(i2).l(0);
                i3 = ((e) hb3Var).currentAccount;
                gab.c(i3).l(1);
                i4 = ((e) hb3Var).currentAccount;
                gab.c(i4).l(2);
                eb3Var.g3 = true;
                eb3Var.J1();
                eb3Var.K1(true);
                return;
            }
            db3 db3Var = db3VarArr[i5];
            if (db3Var.c > 0) {
                arrayList.add(Integer.valueOf(db3Var.d));
            }
            i5++;
        }
    }

    @Override
    public final int run() {
        eb3 eb3Var = this.a;
        ArrayList arrayList = eb3Var.l3;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (((za3) arrayList.get(i)).a == 5) {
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
        eb3Var.i3.g1(i, am.M(60.0f));
        return i;
    }
}
