package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ba3 implements f99, fe {
    public final fa3 a;

    public ba3(fa3 fa3Var) {
        this.a = fa3Var;
    }

    @Override
    public final int run() {
        fa3 fa3Var = this.a;
        ArrayList arrayList = fa3Var.k3;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (((aa3) arrayList.get(i)).a == 5) {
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
        fa3Var.h3.g1(i, hm.L(60.0f));
        return i;
    }

    @Override
    public final void v(ie ieVar, int i) {
        int i2;
        int i3;
        int i4;
        fa3 fa3Var = this.a;
        ia3 ia3Var = fa3Var.w3;
        ArrayList arrayList = fa3Var.n3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            ea3[] ea3VarArr = fa3Var.o3;
            if (i5 >= ea3VarArr.length) {
                i2 = ((e) ia3Var).currentAccount;
                u4b.c(i2).l(0);
                i3 = ((e) ia3Var).currentAccount;
                u4b.c(i3).l(1);
                i4 = ((e) ia3Var).currentAccount;
                u4b.c(i4).l(2);
                fa3Var.f3 = true;
                fa3Var.E1();
                fa3Var.F1(true);
                return;
            }
            ea3 ea3Var = ea3VarArr[i5];
            if (ea3Var.c > 0) {
                arrayList.add(Integer.valueOf(ea3Var.d));
            }
            i5++;
        }
    }
}
