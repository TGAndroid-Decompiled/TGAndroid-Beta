package defpackage;

import java.util.Iterator;
public final class m7c implements td {
    public final o7c a;

    public m7c(o7c o7cVar) {
        this.a = o7cVar;
    }

    @Override
    public final void r(wd wdVar, int i) {
        r7c r7cVar = this.a.a;
        Iterator it = r7cVar.e.iterator();
        while (it.hasNext()) {
            r7cVar.Z(((Integer) it.next()).intValue());
        }
        r7cVar.e.clear();
        r7cVar.a0();
    }
}
