package defpackage;

import java.util.Iterator;
public final class g8c implements vd {
    public final i8c a;

    public g8c(i8c i8cVar) {
        this.a = i8cVar;
    }

    @Override
    public final void m(de deVar, int i) {
        l8c l8cVar = this.a.a;
        Iterator it = l8cVar.e.iterator();
        while (it.hasNext()) {
            l8cVar.Z(((Integer) it.next()).intValue());
        }
        l8cVar.e.clear();
        l8cVar.a0();
    }
}
