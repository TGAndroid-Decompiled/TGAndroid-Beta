package defpackage;

import java.lang.ref.WeakReference;
public final class bud extends ttd {
    public final WeakReference c;

    public bud(dud dudVar) {
        super((byte) 1);
        this.c = new WeakReference(dudVar);
    }

    @Override
    public final void U(wvd wvdVar) {
        dud dudVar = (dud) this.c.get();
        if (dudVar == null) {
            return;
        }
        ztd ztdVar = new ztd(this, dudVar, dudVar, wvdVar);
        eud eudVar = dudVar.a.e;
        eudVar.sendMessage(eudVar.obtainMessage(1, ztdVar));
    }
}
