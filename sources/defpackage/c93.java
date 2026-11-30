package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class c93 implements w89, ed {
    public final g93 a;

    public c93(g93 g93Var) {
        this.a = g93Var;
    }

    @Override
    public final int run() {
        g93 g93Var = this.a;
        ArrayList arrayList = g93Var.k3;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (((b93) arrayList.get(i)).a == 5) {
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
        g93Var.h3.g1(i, gl.M(60.0f));
        return i;
    }

    @Override
    public final void w(hd hdVar, int i) {
        int i2;
        int i3;
        int i4;
        g93 g93Var = this.a;
        j93 j93Var = g93Var.w3;
        ArrayList arrayList = g93Var.n3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            f93[] f93VarArr = g93Var.o3;
            if (i5 >= f93VarArr.length) {
                i2 = ((e) j93Var).currentAccount;
                o4b.c(i2).l(0);
                i3 = ((e) j93Var).currentAccount;
                o4b.c(i3).l(1);
                i4 = ((e) j93Var).currentAccount;
                o4b.c(i4).l(2);
                g93Var.f3 = true;
                g93Var.F1();
                g93Var.G1(true);
                return;
            }
            f93 f93Var = f93VarArr[i5];
            if (f93Var.c > 0) {
                arrayList.add(Integer.valueOf(f93Var.d));
            }
            i5++;
        }
    }
}
