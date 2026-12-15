package defpackage;

import java.util.Iterator;
public final class cac implements vd {
    public final eac a;

    public cac(eac eacVar) {
        this.a = eacVar;
    }

    @Override
    public final void o(de deVar, int i) {
        hac hacVar = this.a.a;
        Iterator it = hacVar.e.iterator();
        while (it.hasNext()) {
            hacVar.a0(((Integer) it.next()).intValue());
        }
        hacVar.e.clear();
        hacVar.b0();
    }
}
