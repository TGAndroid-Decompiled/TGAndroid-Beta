package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class a45 implements kc4, z55, bk0 {
    public final w45 a;

    public a45(w45 w45Var) {
        this.a = w45Var;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        mta mtaVar = this.a.u2;
        if (mtaVar != null) {
            mtaVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void e(fk0 fk0Var, List list) {
        int i;
        w45 w45Var = this.a;
        ArrayList arrayList = w45Var.f2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ix8 ix8Var = (ix8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    o35 o35Var = (o35) obj;
                    if (o35Var.h() != null && o35Var.h().equals(ix8Var.c)) {
                        o35Var.g = ix8Var;
                        if (o35Var.f() > j) {
                            j = o35Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((o35) obj2).f = j;
        }
        nm.h3(new zk4(w45Var, (byte) 28));
    }

    @Override
    public final int k() {
        return aje.u0(aje.V5, this.a.K0);
    }

    @Override
    public final void a0(float f, int i) {
    }
}
