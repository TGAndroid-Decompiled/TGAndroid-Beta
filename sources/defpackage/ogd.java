package defpackage;

import java.lang.ref.WeakReference;
public final class ogd extends ggd {
    public final WeakReference c;

    public ogd(qgd qgdVar) {
        super((byte) 1);
        this.c = new WeakReference(qgdVar);
    }

    @Override
    public final void U(jid jidVar) {
        qgd qgdVar = (qgd) this.c.get();
        if (qgdVar == null) {
            return;
        }
        mgd mgdVar = new mgd(this, qgdVar, qgdVar, jidVar);
        rgd rgdVar = qgdVar.a.e;
        rgdVar.sendMessage(rgdVar.obtainMessage(1, mgdVar));
    }
}
