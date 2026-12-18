package defpackage;

import java.util.Iterator;
public final class mic implements wd {
    public final pic a;

    public mic(pic picVar) {
        this.a = picVar;
    }

    @Override
    public final void p(ee eeVar, int i) {
        sic sicVar = this.a.a;
        Iterator it = sicVar.e.iterator();
        while (it.hasNext()) {
            sicVar.g0(((Integer) it.next()).intValue());
        }
        sicVar.e.clear();
        sicVar.h0();
    }
}
