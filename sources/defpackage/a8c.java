package defpackage;

import java.util.Iterator;
public final class a8c implements ud {
    public final c8c a;

    public a8c(c8c c8cVar) {
        this.a = c8cVar;
    }

    @Override
    public final void p(ce ceVar, int i) {
        f8c f8cVar = this.a.a;
        Iterator it = f8cVar.e.iterator();
        while (it.hasNext()) {
            f8cVar.a0(((Integer) it.next()).intValue());
        }
        f8cVar.e.clear();
        f8cVar.b0();
    }
}
