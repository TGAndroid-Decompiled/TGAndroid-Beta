package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class f93 implements ca9, fd {
    public final j93 a;

    public f93(j93 j93Var) {
        this.a = j93Var;
    }

    @Override
    public final int run() {
        j93 j93Var = this.a;
        ArrayList arrayList = j93Var.k3;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (((e93) arrayList.get(i)).a == 5) {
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
        j93Var.h3.g1(i, hl.M(60.0f));
        return i;
    }

    @Override
    public final void u(id idVar, int i) {
        int i2;
        int i3;
        int i4;
        j93 j93Var = this.a;
        m93 m93Var = j93Var.w3;
        ArrayList arrayList = j93Var.n3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            i93[] i93VarArr = j93Var.o3;
            if (i5 >= i93VarArr.length) {
                i2 = ((e) m93Var).currentAccount;
                u5b.c(i2).l(0);
                i3 = ((e) m93Var).currentAccount;
                u5b.c(i3).l(1);
                i4 = ((e) m93Var).currentAccount;
                u5b.c(i4).l(2);
                j93Var.f3 = true;
                j93Var.F1();
                j93Var.G1(true);
                return;
            }
            i93 i93Var = i93VarArr[i5];
            if (i93Var.c > 0) {
                arrayList.add(Integer.valueOf(i93Var.d));
            }
            i5++;
        }
    }
}
