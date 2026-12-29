package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class b45 implements lc4, a65, bk0 {
    public final x45 a;

    public b45(x45 x45Var) {
        this.a = x45Var;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        gva gvaVar = this.a.u2;
        if (gvaVar != null) {
            gvaVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void e(fk0 fk0Var, List list) {
        int i;
        x45 x45Var = this.a;
        ArrayList arrayList = x45Var.f2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            zy8 zy8Var = (zy8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    p35 p35Var = (p35) obj;
                    if (p35Var.h() != null && p35Var.h().equals(zy8Var.c)) {
                        p35Var.g = zy8Var;
                        if (p35Var.f() > j) {
                            j = p35Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((p35) obj2).f = j;
        }
        nm.h3(new al4(x45Var, (byte) 28));
    }

    @Override
    public final int k() {
        return yle.u0(yle.V5, this.a.K0);
    }

    @Override
    public final void V(float f, int i) {
    }
}
