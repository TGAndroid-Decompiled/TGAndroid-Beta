package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class s25 implements nb4, g45, lj0 {
    public final n35 a;

    public s25(n35 n35Var) {
        this.a = n35Var;
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
        int i;
        n35 n35Var = this.a;
        ArrayList arrayList = n35Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ox8 ox8Var = (ox8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    f25 f25Var = (f25) obj;
                    if (f25Var.h() != null && f25Var.h().equals(ox8Var.c)) {
                        f25Var.h = ox8Var;
                        if (f25Var.f() > j) {
                            j = f25Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((f25) obj2).g = j;
        }
        bm.f3(new il4(n35Var, (byte) 20));
    }

    @Override
    public final int h() {
        return vxb.u0(vxb.V5, this.a.H0);
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        yua yuaVar = this.a.r2;
        if (yuaVar != null) {
            yuaVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void F(float f, int i) {
    }
}
