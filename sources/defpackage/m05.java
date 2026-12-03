package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class m05 implements ta4, c25, aj0 {
    public final i15 a;

    public m05(i15 i15Var) {
        this.a = i15Var;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        bra braVar = this.a.q2;
        if (braVar != null) {
            braVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void f(fj0 fj0Var, List list) {
        int i;
        i15 i15Var = this.a;
        ArrayList arrayList = i15Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            gu8 gu8Var = (gu8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    zz4 zz4Var = (zz4) obj;
                    if (zz4Var.h() != null && zz4Var.h().equals(gu8Var.c)) {
                        zz4Var.h = gu8Var;
                        if (zz4Var.f() > j) {
                            j = zz4Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((zz4) obj2).g = j;
        }
        pl.e3(new vl4(i15Var, (byte) 18));
    }

    @Override
    public final int g() {
        return wtb.v0(wtb.b6, this.a.H0);
    }

    @Override
    public final void G(float f, int i) {
    }
}
