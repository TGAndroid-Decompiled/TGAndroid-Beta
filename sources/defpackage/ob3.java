package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ob3 implements of9, vd {
    public final sb3 a;

    public ob3(sb3 sb3Var) {
        this.a = sb3Var;
    }

    @Override
    public final void o(de deVar, int i) {
        int i2;
        int i3;
        int i4;
        sb3 sb3Var = this.a;
        vb3 vb3Var = sb3Var.x3;
        ArrayList arrayList = sb3Var.o3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            rb3[] rb3VarArr = sb3Var.p3;
            if (i5 >= rb3VarArr.length) {
                i2 = ((e) vb3Var).currentAccount;
                wbb.c(i2).l(0);
                i3 = ((e) vb3Var).currentAccount;
                wbb.c(i3).l(1);
                i4 = ((e) vb3Var).currentAccount;
                wbb.c(i4).l(2);
                sb3Var.g3 = true;
                sb3Var.J1();
                sb3Var.K1(true);
                return;
            }
            rb3 rb3Var = rb3VarArr[i5];
            if (rb3Var.c > 0) {
                arrayList.add(Integer.valueOf(rb3Var.d));
            }
            i5++;
        }
    }

    @Override
    public final int run() {
        sb3 sb3Var = this.a;
        ArrayList arrayList = sb3Var.l3;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (((nb3) arrayList.get(i)).a == 5) {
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
        sb3Var.i3.g1(i, bm.M(60.0f));
        return i;
    }
}
