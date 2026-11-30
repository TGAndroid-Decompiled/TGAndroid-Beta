package defpackage;

import java.lang.ref.WeakReference;
public final class nad extends fad {
    public final WeakReference c;

    public nad(pad padVar) {
        super((byte) 1);
        this.c = new WeakReference(padVar);
    }

    @Override
    public final void U(icd icdVar) {
        pad padVar = (pad) this.c.get();
        if (padVar == null) {
            return;
        }
        lad ladVar = new lad(this, padVar, padVar, icdVar);
        qad qadVar = padVar.a.e;
        qadVar.sendMessage(qadVar.obtainMessage(1, ladVar));
    }
}
