package defpackage;

import java.util.Iterator;
public final class u4c implements ed {
    public final w4c a;

    public u4c(w4c w4cVar) {
        this.a = w4cVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        z4c z4cVar = this.a.a;
        Iterator it = z4cVar.e.iterator();
        while (it.hasNext()) {
            z4cVar.Y(((Integer) it.next()).intValue());
        }
        z4cVar.e.clear();
        z4cVar.Z();
    }
}
