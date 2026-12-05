package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class u05 implements sa4, k25, aj0 {
    public final q15 a;

    public u05(q15 q15Var) {
        this.a = q15Var;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        nsa nsaVar = this.a.q2;
        if (nsaVar != null) {
            nsaVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void b(fj0 fj0Var, List list) {
        int i;
        q15 q15Var = this.a;
        ArrayList arrayList = q15Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            nv8 nv8Var = (nv8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    h05 h05Var = (h05) obj;
                    if (h05Var.h() != null && h05Var.h().equals(nv8Var.c)) {
                        h05Var.h = nv8Var;
                        if (h05Var.f() > j) {
                            j = h05Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((h05) obj2).g = j;
        }
        pl.e3(new qk4(q15Var, (byte) 19));
    }

    @Override
    public final int g() {
        return lvb.v0(lvb.b6, this.a.H0);
    }

    @Override
    public final void J(float f, int i) {
    }
}
