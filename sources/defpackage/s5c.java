package defpackage;

import java.util.Iterator;
public final class s5c implements md {
    public final u5c a;

    public s5c(u5c u5cVar) {
        this.a = u5cVar;
    }

    @Override
    public final void n(pd pdVar, int i) {
        x5c x5cVar = this.a.a;
        Iterator it = x5cVar.e.iterator();
        while (it.hasNext()) {
            x5cVar.Z(((Integer) it.next()).intValue());
        }
        x5cVar.e.clear();
        x5cVar.a0();
    }
}
