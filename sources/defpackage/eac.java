package defpackage;

import java.util.Iterator;
public final class eac implements vd {
    public final gac a;

    public eac(gac gacVar) {
        this.a = gacVar;
    }

    @Override
    public final void o(de deVar, int i) {
        jac jacVar = this.a.a;
        Iterator it = jacVar.e.iterator();
        while (it.hasNext()) {
            jacVar.a0(((Integer) it.next()).intValue());
        }
        jacVar.e.clear();
        jacVar.b0();
    }
}
