package defpackage;

import java.lang.ref.WeakReference;
public final class qcd extends icd {
    public final WeakReference c;

    public qcd(scd scdVar) {
        super((byte) 1);
        this.c = new WeakReference(scdVar);
    }

    @Override
    public final void U(led ledVar) {
        scd scdVar = (scd) this.c.get();
        if (scdVar == null) {
            return;
        }
        ocd ocdVar = new ocd(this, scdVar, scdVar, ledVar);
        tcd tcdVar = scdVar.a.e;
        tcdVar.sendMessage(tcdVar.obtainMessage(1, ocdVar));
    }
}
