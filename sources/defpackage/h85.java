package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class h85 implements hg4, ha5, xk0 {
    public final c95 a;

    public h85(c95 c95Var) {
        this.a = c95Var;
    }

    @Override
    public final void b(bl0 bl0Var, List list) {
        int i;
        c95 c95Var = this.a;
        ArrayList arrayList = c95Var.f2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            b69 b69Var = (b69) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    v75 v75Var = (v75) obj;
                    if (v75Var.h() != null && v75Var.h().equals(b69Var.c)) {
                        v75Var.h = b69Var;
                        if (v75Var.f() > j) {
                            j = v75Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((v75) obj2).g = j;
        }
        cn.g3(new dp4(c95Var, (byte) 26));
    }

    @Override
    public final int i() {
        return l8c.u0(l8c.V5, this.a.K0);
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        v4b v4bVar = this.a.u2;
        if (v4bVar != null) {
            v4bVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}
