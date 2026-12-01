package defpackage;

import java.lang.ref.WeakReference;
public final class qbd extends ibd {
    public final WeakReference c;

    public qbd(sbd sbdVar) {
        super((byte) 1);
        this.c = new WeakReference(sbdVar);
    }

    @Override
    public final void U(ldd lddVar) {
        sbd sbdVar = (sbd) this.c.get();
        if (sbdVar == null) {
            return;
        }
        obd obdVar = new obd(this, sbdVar, sbdVar, lddVar);
        tbd tbdVar = sbdVar.a.e;
        tbdVar.sendMessage(tbdVar.obtainMessage(1, obdVar));
    }
}
