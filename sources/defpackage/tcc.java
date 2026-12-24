package defpackage;

import java.util.Iterator;
public final class tcc implements vd {
    public final vcc a;

    public tcc(vcc vccVar) {
        this.a = vccVar;
    }

    @Override
    public final void u(de deVar, int i) {
        ycc yccVar = this.a.a;
        Iterator it = yccVar.e.iterator();
        while (it.hasNext()) {
            yccVar.Z(((Integer) it.next()).intValue());
        }
        yccVar.e.clear();
        yccVar.a0();
    }
}
