package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class e25 implements za4, v35, lj0 {
    public final a35 a;

    public e25(a35 a35Var) {
        this.a = a35Var;
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
        int i;
        a35 a35Var = this.a;
        ArrayList arrayList = a35Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ow8 ow8Var = (ow8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    r15 r15Var = (r15) obj;
                    if (r15Var.h() != null && r15Var.h().equals(ow8Var.c)) {
                        r15Var.h = ow8Var;
                        if (r15Var.f() > j) {
                            j = r15Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((r15) obj2).g = j;
        }
        am.f3(new wk4(a35Var, (byte) 20));
    }

    @Override
    public final int f() {
        return jwb.w0(jwb.b6, this.a.H0);
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        qta qtaVar = this.a.r2;
        if (qtaVar != null) {
            qtaVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void I(float f, int i) {
    }
}
