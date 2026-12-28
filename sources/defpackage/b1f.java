package defpackage;

import java.util.ArrayList;
public final class b1f implements rcb {
    public final x7c a;
    public final g1f b;

    public b1f(g1f g1fVar, x7c x7cVar) {
        this.b = g1fVar;
        this.a = x7cVar;
    }

    @Override
    public final void a() {
        g1f g1fVar = this.b;
        of9 adapter = g1fVar.n.getAdapter();
        f1f f1fVar = g1fVar.s;
        x7c x7cVar = this.a;
        int i = 0;
        if (adapter == f1fVar) {
            while (i < f1fVar.e.size()) {
                rrc rrcVar = (rrc) f1fVar.e.get(i);
                if (rrcVar.set.id == x7cVar.id) {
                    f1fVar.F(rrcVar, null);
                    return;
                }
                i++;
            }
            return;
        }
        zcb zcbVar = g1fVar.w;
        ArrayList arrayList = zcbVar.I;
        while (i < arrayList.size()) {
            rrc rrcVar2 = (rrc) arrayList.get(i);
            if (rrcVar2.set.id == x7cVar.id) {
                zcbVar.F(rrcVar2, null);
                return;
            }
            i++;
        }
    }
}
