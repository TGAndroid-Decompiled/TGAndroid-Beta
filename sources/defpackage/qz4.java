package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class qz4 implements y94, g15, mi0 {
    public final m05 a;

    public qz4(m05 m05Var) {
        this.a = m05Var;
    }

    @Override
    public final void b(ri0 ri0Var, List list) {
        int i;
        m05 m05Var = this.a;
        ArrayList arrayList = m05Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            lt8 lt8Var = (lt8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    dz4 dz4Var = (dz4) obj;
                    if (dz4Var.h() != null && dz4Var.h().equals(lt8Var.c)) {
                        dz4Var.h = lt8Var;
                        if (dz4Var.f() > j) {
                            j = dz4Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((dz4) obj2).g = j;
        }
        gl.d3(new lj4(m05Var, (byte) 19));
    }

    @Override
    public final int g() {
        return zsb.v0(zsb.b6, this.a.H0);
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        hqa hqaVar = this.a.q2;
        if (hqaVar != null) {
            hqaVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
