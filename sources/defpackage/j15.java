package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class j15 implements ka4, g35, vj0 {
    public final d25 a;

    public j15(d25 d25Var) {
        this.a = d25Var;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        poa poaVar = this.a.u2;
        if (poaVar != null) {
            poaVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void d(zj0 zj0Var, List list) {
        int i;
        d25 d25Var = this.a;
        ArrayList arrayList = d25Var.f2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            zt8 zt8Var = (zt8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    y05 y05Var = (y05) obj;
                    if (y05Var.h() != null && y05Var.h().equals(zt8Var.c)) {
                        y05Var.g = zt8Var;
                        if (y05Var.f() > j) {
                            j = y05Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((y05) obj2).f = j;
        }
        pm.h3(new lj4(d25Var, (byte) 25));
    }

    @Override
    public final int h() {
        return ave.u0(ave.V5, this.a.K0);
    }

    @Override
    public final void G0(float f, int i) {
    }
}
