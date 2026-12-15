package defpackage;

import java.util.Iterator;
public final class aac implements vd {
    public final cac a;

    public aac(cac cacVar) {
        this.a = cacVar;
    }

    @Override
    public final void o(de deVar, int i) {
        fac facVar = this.a.a;
        Iterator it = facVar.e.iterator();
        while (it.hasNext()) {
            facVar.a0(((Integer) it.next()).intValue());
        }
        facVar.e.clear();
        facVar.b0();
    }
}
