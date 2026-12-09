package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class cb3 implements se9, vd {
    public final gb3 a;

    public cb3(gb3 gb3Var) {
        this.a = gb3Var;
    }

    @Override
    public final void m(de deVar, int i) {
        int i2;
        int i3;
        int i4;
        gb3 gb3Var = this.a;
        jb3 jb3Var = gb3Var.x3;
        ArrayList arrayList = gb3Var.o3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            fb3[] fb3VarArr = gb3Var.p3;
            if (i5 >= fb3VarArr.length) {
                i2 = ((e) jb3Var).currentAccount;
                lab.c(i2).l(0);
                i3 = ((e) jb3Var).currentAccount;
                lab.c(i3).l(1);
                i4 = ((e) jb3Var).currentAccount;
                lab.c(i4).l(2);
                gb3Var.g3 = true;
                gb3Var.J1();
                gb3Var.K1(true);
                return;
            }
            fb3 fb3Var = fb3VarArr[i5];
            if (fb3Var.c > 0) {
                arrayList.add(Integer.valueOf(fb3Var.d));
            }
            i5++;
        }
    }

    @Override
    public final int run() {
        gb3 gb3Var = this.a;
        ArrayList arrayList = gb3Var.l3;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (((bb3) arrayList.get(i)).a == 5) {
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
        gb3Var.i3.g1(i, bm.M(60.0f));
        return i;
    }
}
