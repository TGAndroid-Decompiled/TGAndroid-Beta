package defpackage;

import java.util.Iterator;
public final class v3e implements ve {
    public final x3e a;

    public v3e(x3e x3eVar) {
        this.a = x3eVar;
    }

    @Override
    public final void o(df dfVar, int i) {
        a4e a4eVar = this.a.a;
        Iterator it = a4eVar.e.iterator();
        while (it.hasNext()) {
            a4eVar.h0(((Integer) it.next()).intValue());
        }
        a4eVar.e.clear();
        a4eVar.i0();
    }
}
