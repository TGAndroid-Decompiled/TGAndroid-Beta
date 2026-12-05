package defpackage;

import java.util.Iterator;
public final class g7c implements nd {
    public final i7c a;

    public g7c(i7c i7cVar) {
        this.a = i7cVar;
    }

    @Override
    public final void n(qd qdVar, int i) {
        l7c l7cVar = this.a.a;
        Iterator it = l7cVar.e.iterator();
        while (it.hasNext()) {
            l7cVar.Z(((Integer) it.next()).intValue());
        }
        l7cVar.e.clear();
        l7cVar.a0();
    }
}
