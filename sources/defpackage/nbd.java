package defpackage;

import java.lang.ref.WeakReference;
public final class nbd extends fbd {
    public final WeakReference c;

    public nbd(pbd pbdVar) {
        super((byte) 1);
        this.c = new WeakReference(pbdVar);
    }

    @Override
    public final void U(idd iddVar) {
        pbd pbdVar = (pbd) this.c.get();
        if (pbdVar == null) {
            return;
        }
        lbd lbdVar = new lbd(this, pbdVar, pbdVar, iddVar);
        qbd qbdVar = pbdVar.a.e;
        qbdVar.sendMessage(qbdVar.obtainMessage(1, lbdVar));
    }
}
