package defpackage;

import java.util.Iterator;
public final class v2c implements fe {
    public final x2c a;

    public v2c(x2c x2cVar) {
        this.a = x2cVar;
    }

    @Override
    public final void v(ie ieVar, int i) {
        a3c a3cVar = this.a.a;
        Iterator it = a3cVar.e.iterator();
        while (it.hasNext()) {
            a3cVar.Z(((Integer) it.next()).intValue());
        }
        a3cVar.e.clear();
        a3cVar.a0();
    }
}
