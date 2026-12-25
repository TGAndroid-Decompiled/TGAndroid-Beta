package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class f85 implements fg4, fa5, xk0 {
    public final b95 a;

    public f85(b95 b95Var) {
        this.a = b95Var;
    }

    @Override
    public final void b(bl0 bl0Var, List list) {
        int i;
        b95 b95Var = this.a;
        ArrayList arrayList = b95Var.f2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            c59 c59Var = (c59) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    s75 s75Var = (s75) obj;
                    if (s75Var.h() != null && s75Var.h().equals(c59Var.c)) {
                        s75Var.h = c59Var;
                        if (s75Var.f() > j) {
                            j = s75Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((s75) obj2).g = j;
        }
        cn.g3(new yo4(b95Var, (byte) 28));
    }

    @Override
    public final int i() {
        return d7c.u0(d7c.V5, this.a.K0);
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        v3b v3bVar = this.a.u2;
        if (v3bVar != null) {
            v3bVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void u0(float f, int i) {
    }
}
