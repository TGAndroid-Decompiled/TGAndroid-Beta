package defpackage;

import java.util.Iterator;
public final class m6f implements te {
    public final qf1 a;

    public m6f(qf1 qf1Var) {
        this.a = qf1Var;
    }

    @Override
    public final void q(bf bfVar, int i) {
        o6f o6fVar = (o6f) this.a.b;
        Iterator it = o6fVar.e.iterator();
        while (it.hasNext()) {
            o6fVar.e0(((Integer) it.next()).intValue());
        }
        o6fVar.e.clear();
        o6fVar.f0();
    }
}
