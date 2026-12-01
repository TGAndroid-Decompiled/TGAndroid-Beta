package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class rz4 implements z94, h15, mi0 {
    public final n05 a;

    public rz4(n05 n05Var) {
        this.a = n05Var;
    }

    @Override
    public final void b(ri0 ri0Var, List list) {
        int i;
        n05 n05Var = this.a;
        ArrayList arrayList = n05Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ot8 ot8Var = (ot8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ez4 ez4Var = (ez4) obj;
                    if (ez4Var.h() != null && ez4Var.h().equals(ot8Var.c)) {
                        ez4Var.h = ot8Var;
                        if (ez4Var.f() > j) {
                            j = ez4Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((ez4) obj2).g = j;
        }
        gl.d3(new ql4(n05Var, (byte) 17));
    }

    @Override
    public final int g() {
        return ctb.v0(ctb.b6, this.a.H0);
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        kqa kqaVar = this.a.q2;
        if (kqaVar != null) {
            kqaVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
