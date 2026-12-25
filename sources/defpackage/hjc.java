package defpackage;

import java.util.Iterator;
public final class hjc implements we {
    public final jjc a;

    public hjc(jjc jjcVar) {
        this.a = jjcVar;
    }

    @Override
    public final void y(ef efVar, int i) {
        mjc mjcVar = this.a.a;
        Iterator it = mjcVar.e.iterator();
        while (it.hasNext()) {
            mjcVar.g0(((Integer) it.next()).intValue());
        }
        mjcVar.e.clear();
        mjcVar.h0();
    }
}
