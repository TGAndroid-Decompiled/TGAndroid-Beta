package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class c85 implements ag4, ba5, uk0 {
    public final x85 a;

    public c85(x85 x85Var) {
        this.a = x85Var;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        n4b n4bVar = this.a.u2;
        if (n4bVar != null) {
            n4bVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void b(yk0 yk0Var, List list) {
        int i;
        x85 x85Var = this.a;
        ArrayList arrayList = x85Var.f2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            w59 w59Var = (w59) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    p75 p75Var = (p75) obj;
                    if (p75Var.h() != null && p75Var.h().equals(w59Var.c)) {
                        p75Var.h = w59Var;
                        if (p75Var.f() > j) {
                            j = p75Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((p75) obj2).g = j;
        }
        an.h3(new bp4(x85Var, (byte) 26));
    }

    @Override
    public final int c() {
        return ord.u0(ord.V5, this.a.K0);
    }

    @Override
    public final void e0(float f, int i) {
    }
}
