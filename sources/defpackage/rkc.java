package defpackage;

import java.util.Iterator;
public final class rkc implements we {
    public final tkc a;

    public rkc(tkc tkcVar) {
        this.a = tkcVar;
    }

    @Override
    public final void y(ef efVar, int i) {
        wkc wkcVar = this.a.a;
        Iterator it = wkcVar.e.iterator();
        while (it.hasNext()) {
            wkcVar.g0(((Integer) it.next()).intValue());
        }
        wkcVar.e.clear();
        wkcVar.h0();
    }
}
