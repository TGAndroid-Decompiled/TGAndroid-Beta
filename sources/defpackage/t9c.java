package defpackage;

import java.util.Iterator;
public final class t9c implements vd {
    public final v9c a;

    public t9c(v9c v9cVar) {
        this.a = v9cVar;
    }

    @Override
    public final void o(de deVar, int i) {
        y9c y9cVar = this.a.a;
        Iterator it = y9cVar.e.iterator();
        while (it.hasNext()) {
            y9cVar.a0(((Integer) it.next()).intValue());
        }
        y9cVar.e.clear();
        y9cVar.b0();
    }
}
