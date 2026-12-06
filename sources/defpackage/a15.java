package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class a15 implements wa4, q25, fj0 {
    public final w15 a;

    public a15(w15 w15Var) {
        this.a = w15Var;
    }

    @Override
    public final void g(kj0 kj0Var, List list) {
        int i;
        w15 w15Var = this.a;
        ArrayList arrayList = w15Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            sv8 sv8Var = (sv8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    n05 n05Var = (n05) obj;
                    if (n05Var.h() != null && n05Var.h().equals(sv8Var.c)) {
                        n05Var.h = sv8Var;
                        if (n05Var.f() > j) {
                            j = n05Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((n05) obj2).g = j;
        }
        ul.e3(new sk4(w15Var, (byte) 19));
    }

    @Override
    public final int i() {
        return svb.w0(svb.b6, this.a.H0);
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        ata ataVar = this.a.q2;
        if (ataVar != null) {
            ataVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void J(float f, int i) {
    }
}
