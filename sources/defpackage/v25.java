package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class v25 implements qb4, j45, lj0 {
    public final q35 a;

    public v25(q35 q35Var) {
        this.a = q35Var;
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
        int i;
        q35 q35Var = this.a;
        ArrayList arrayList = q35Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            sx8 sx8Var = (sx8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    i25 i25Var = (i25) obj;
                    if (i25Var.h() != null && i25Var.h().equals(sx8Var.c)) {
                        i25Var.h = sx8Var;
                        if (i25Var.f() > j) {
                            j = i25Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((i25) obj2).g = j;
        }
        bm.f3(new ll4(q35Var, (byte) 20));
    }

    @Override
    public final int h() {
        return eyb.u0(eyb.V5, this.a.H0);
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        cva cvaVar = this.a.r2;
        if (cvaVar != null) {
            cvaVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void E(float f, int i) {
    }
}
