package defpackage;

import java.util.Iterator;
public final class r5c implements md {
    public final t5c a;

    public r5c(t5c t5cVar) {
        this.a = t5cVar;
    }

    @Override
    public final void n(pd pdVar, int i) {
        w5c w5cVar = this.a.a;
        Iterator it = w5cVar.e.iterator();
        while (it.hasNext()) {
            w5cVar.Z(((Integer) it.next()).intValue());
        }
        w5cVar.e.clear();
        w5cVar.a0();
    }
}
