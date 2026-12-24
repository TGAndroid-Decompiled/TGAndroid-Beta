package defpackage;

import java.lang.ref.WeakReference;
public final class lkd extends dkd {
    public final WeakReference c;

    public lkd(nkd nkdVar) {
        super((byte) 1);
        this.c = new WeakReference(nkdVar);
    }

    @Override
    public final void U(gmd gmdVar) {
        nkd nkdVar = (nkd) this.c.get();
        if (nkdVar == null) {
            return;
        }
        jkd jkdVar = new jkd(this, nkdVar, nkdVar, gmdVar);
        okd okdVar = nkdVar.a.e;
        okdVar.sendMessage(okdVar.obtainMessage(1, jkdVar));
    }
}
