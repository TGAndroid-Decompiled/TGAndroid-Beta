package defpackage;

import java.util.ArrayList;
public final class t4f implements keb {
    public final oac a;
    public final y4f b;

    public t4f(y4f y4fVar, oac oacVar) {
        this.b = y4fVar;
        this.a = oacVar;
    }

    @Override
    public final void a() {
        y4f y4fVar = this.b;
        gh9 adapter = y4fVar.n.getAdapter();
        x4f x4fVar = y4fVar.s;
        oac oacVar = this.a;
        int i = 0;
        if (adapter == x4fVar) {
            while (i < x4fVar.e.size()) {
                juc jucVar = (juc) x4fVar.e.get(i);
                if (jucVar.set.id == oacVar.id) {
                    x4fVar.F(jucVar, null);
                    return;
                }
                i++;
            }
            return;
        }
        seb sebVar = y4fVar.w;
        ArrayList arrayList = sebVar.I;
        while (i < arrayList.size()) {
            juc jucVar2 = (juc) arrayList.get(i);
            if (jucVar2.set.id == oacVar.id) {
                sebVar.F(jucVar2, null);
                return;
            }
            i++;
        }
    }
}
